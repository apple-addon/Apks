package U8;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f22222a;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean c(View view);
    }

    public c(a aVar, int i10) {
        this.f22222a = aVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        return this.f22222a.c(view);
    }
}
