package p075D9;

import android.content.Context;
import android.view.View;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent;
import com.apple.android.music.model.BaseContentItem;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import java.lang.ref.WeakReference;
import p046C2.C0475a;
import p324P9.C4592d;
import p324P9.C4594f;

/* JADX INFO: renamed from: D9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0826c extends RemoveFromLibraryMLAction {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f2803k = 0;

    /* JADX INFO: renamed from: j */
    public final WeakReference<Context> f2804j;

    public C0826c(WeakReference<Context> weakReference, BaseContentItem baseContentItem) {
        super(baseContentItem);
        this.f2804j = weakReference;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: d */
    public final void mo1470d() {
        try {
            m1478b();
            try {
                mo1480e(new C0475a(this, 1));
            } catch (Exception unused) {
                mo1477a();
            }
        } catch (Exception unused2) {
            mo1477a();
        }
    }

    @Override // com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction, p075D9.AbstractC0840q
    /* JADX INFO: renamed from: l */
    public final View.OnClickListener mo1471l() {
        return new ViewOnClickListenerC0825b(this, 0);
    }

    @Override // p075D9.AbstractC0840q
    /* JADX INFO: renamed from: o */
    public final Snackbar.C17660a mo1472o() {
        return new a();
    }

    /* JADX INFO: renamed from: D9.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Snackbar.C17660a {
        public a() {
        }

        @Override // com.google.android.material.snackbar.Snackbar.C17660a, com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC17657e
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ void mo1474b(BaseTransientBottomBar baseTransientBottomBar) {
        }

        @Override // com.google.android.material.snackbar.Snackbar.C17660a, com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC17657e
        /* JADX INFO: renamed from: c */
        public final void mo1473a(Snackbar snackbar, int i10) {
            BaseContentItem baseContentItem;
            C0826c c0826c = C0826c.this;
            if (!c0826c.f2834d || (baseContentItem = c0826c.f46643h) == null) {
                return;
            }
            C4594f.m6896a(new C4592d(76, new UndoRemoveFromLibraryEvent(baseContentItem.getContentType(), baseContentItem.getPersistentId(), c0826c.f46642g)));
        }

        @Override // com.google.android.material.snackbar.Snackbar.C17660a
        /* JADX INFO: renamed from: d */
        public final void mo1474b(Snackbar snackbar) {
        }
    }
}
