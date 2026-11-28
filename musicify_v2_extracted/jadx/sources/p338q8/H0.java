package p338q8;

import android.view.ViewTreeObserver;
import android.widget.TextView;
import java.text.DateFormat;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f70061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f70062b;

    public H0(TextView textView, String str) {
        this.f70061a = textView;
        this.f70062b = str;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        TextView textView = this.f70061a;
        textView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z10 = (textView.getLayout() == null || textView.getLayout().getText().toString().equalsIgnoreCase(this.f70062b)) ? false : true;
        DateFormat dateFormat = G0.f69971a;
        Objects.toString(textView.getLayout());
        textView.setVisibility(z10 ? 8 : 0);
    }
}
