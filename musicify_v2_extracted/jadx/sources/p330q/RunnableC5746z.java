package p330q;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: renamed from: q.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5746z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f68922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typeface f68923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f68924c;

    public RunnableC5746z(TextView textView, Typeface typeface, int i10) {
        this.f68922a = textView;
        this.f68923b = typeface;
        this.f68924c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f68922a.setTypeface(this.f68923b, this.f68924c);
    }
}
