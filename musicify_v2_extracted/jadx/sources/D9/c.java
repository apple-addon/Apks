package D9;

import android.content.Context;
import android.view.View;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent;
import com.apple.android.music.model.BaseContentItem;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends RemoveFromLibraryMLAction {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f2801k = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference<Context> f2802j;

    public c(WeakReference<Context> weakReference, BaseContentItem baseContentItem) {
        super(baseContentItem);
        this.f2802j = weakReference;
    }

    @Override // D9.e
    public final void d() {
        try {
            b();
            try {
                e(new C2.a(this, 1));
            } catch (Exception unused) {
                a();
            }
        } catch (Exception unused2) {
            a();
        }
    }

    @Override // com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction, D9.q
    public final View.OnClickListener l() {
        return new b(this, 0);
    }

    @Override // D9.q
    public final Snackbar.a o() {
        return new a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Snackbar.a {
        public a() {
        }

        @Override // com.google.android.material.snackbar.Snackbar.a, com.google.android.material.snackbar.BaseTransientBottomBar.e
        public final /* bridge */ /* synthetic */ void b(BaseTransientBottomBar baseTransientBottomBar) {
        }

        @Override // com.google.android.material.snackbar.Snackbar.a, com.google.android.material.snackbar.BaseTransientBottomBar.e
        /* JADX INFO: renamed from: c */
        public final void a(Snackbar snackbar, int i10) {
            BaseContentItem baseContentItem;
            c cVar = c.this;
            if (!cVar.f2832d || (baseContentItem = cVar.f45402h) == null) {
                return;
            }
            P9.f.a(new P9.d(76, new UndoRemoveFromLibraryEvent(baseContentItem.getContentType(), baseContentItem.getPersistentId(), cVar.f45401g)));
        }

        @Override // com.google.android.material.snackbar.Snackbar.a
        /* JADX INFO: renamed from: d */
        public final void b(Snackbar snackbar) {
        }
    }
}
