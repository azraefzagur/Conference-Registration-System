package edu.asu.ceng443.conference.ui.verification;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import edu.asu.ceng443.conference.R;
import edu.asu.ceng443.conference.databinding.FragmentVerificationBinding;
import edu.asu.ceng443.conference.util.ImageUtils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\u001a\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\b\u0010\u001c\u001a\u00020\u000fH\u0002J\b\u0010\u001d\u001a\u00020\u000fH\u0002J\b\u0010\u001e\u001a\u00020\u000fH\u0002J\b\u0010\u001f\u001a\u00020\u000fH\u0002J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\u000fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\u00a8\u0006$"}, d2 = {"Ledu/asu/ceng443/conference/ui/verification/VerificationFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Ledu/asu/ceng443/conference/databinding/FragmentVerificationBinding;", "binding", "getBinding", "()Ledu/asu/ceng443/conference/databinding/FragmentVerificationBinding;", "viewModel", "Ledu/asu/ceng443/conference/ui/verification/VerificationViewModel;", "getViewModel", "()Ledu/asu/ceng443/conference/ui/verification/VerificationViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "hideDetails", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "setBlue", "setGreen", "setNeutral", "setOrange", "setRed", "showFound", "p", "Ledu/asu/ceng443/conference/data/ParticipantEntity;", "showNotFound", "app_debug"})
public final class VerificationFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private edu.asu.ceng443.conference.databinding.FragmentVerificationBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    
    public VerificationFragment() {
        super();
    }
    
    private final edu.asu.ceng443.conference.databinding.FragmentVerificationBinding getBinding() {
        return null;
    }
    
    private final edu.asu.ceng443.conference.ui.verification.VerificationViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void showNotFound() {
    }
    
    private final void showFound(edu.asu.ceng443.conference.data.ParticipantEntity p) {
    }
    
    private final void hideDetails() {
    }
    
    private final void setNeutral() {
    }
    
    private final void setRed() {
    }
    
    private final void setGreen() {
    }
    
    private final void setBlue() {
    }
    
    private final void setOrange() {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}