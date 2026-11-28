package p821q;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: renamed from: q.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC21728z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TextView f70619a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Typeface f70620b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f70621c;

    public RunnableC21728z(TextView textView, Typeface typeface, int i10) {
        this.f70619a = textView;
        this.f70620b = typeface;
        this.f70621c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f70619a.setTypeface(this.f70620b, this.f70621c);
    }
}
