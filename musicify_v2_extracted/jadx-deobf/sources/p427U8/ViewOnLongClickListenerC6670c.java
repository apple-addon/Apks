package p427U8;

import android.view.View;

/* JADX INFO: renamed from: U8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLongClickListenerC6670c implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final a f22508a;

    /* JADX INFO: renamed from: U8.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: c */
        boolean mo9031c(View view);
    }

    public ViewOnLongClickListenerC6670c(a aVar, int i10) {
        this.f22508a = aVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        return this.f22508a.mo9031c(view);
    }
}
