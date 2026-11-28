package p829q8;

import android.view.ViewTreeObserver;
import android.widget.TextView;
import java.text.DateFormat;
import java.util.Objects;

/* JADX INFO: renamed from: q8.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC21989H0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TextView f71769a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f71770b;

    public ViewTreeObserverOnGlobalLayoutListenerC21989H0(TextView textView, String str) {
        this.f71769a = textView;
        this.f71770b = str;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        TextView textView = this.f71769a;
        textView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z10 = (textView.getLayout() == null || textView.getLayout().getText().toString().equalsIgnoreCase(this.f71770b)) ? false : true;
        DateFormat dateFormat = C21972G0.f71679a;
        Objects.toString(textView.getLayout());
        textView.setVisibility(z10 ? 8 : 0);
    }
}
