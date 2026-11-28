package p427U8;

import android.view.View;

/* JADX INFO: renamed from: U8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC6669b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final a f22506a;

    /* JADX INFO: renamed from: b */
    public final int f22507b;

    /* JADX INFO: renamed from: U8.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo9030a(View view, int i10);
    }

    public ViewOnClickListenerC6669b(a aVar, int i10) {
        this.f22506a = aVar;
        this.f22507b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f22506a.mo9030a(view, this.f22507b);
    }
}
