package U8;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f22220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22221b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(View view, int i10);
    }

    public b(a aVar, int i10) {
        this.f22220a = aVar;
        this.f22221b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f22220a.a(view, this.f22221b);
    }
}
