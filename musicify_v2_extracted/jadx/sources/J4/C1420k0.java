package J4;

import android.os.RemoteException;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.google.android.material.search.SearchBar;

/* JADX INFO: renamed from: J4.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1420k0 implements C1391e1.c, Dh.e, p412u2.f, p522zh.e, p488y2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8664b;

    public /* synthetic */ C1420k0(Object obj, int i10) {
        this.f8663a = i10;
        this.f8664b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f8664b;
        switch (this.f8663a) {
            case 1:
                com.apple.android.mediaservices.utils.b bVar = (com.apple.android.mediaservices.utils.b) obj;
                int i10 = AbstractC3407a.f40723k;
                AbstractC3407a abstractC3407a = (AbstractC3407a) obj2;
                if (bVar == null || bVar.b()) {
                    abstractC3407a.setState(1);
                } else {
                    CollectionItemView collectionItemView = (CollectionItemView) bVar.a();
                    collectionItemView.setInLibrary(true);
                    abstractC3407a.f40724a.uniteDataFrom((BaseContentItem) collectionItemView);
                    if (!F9.o.q(abstractC3407a.f40724a.getContentType())) {
                        abstractC3407a.setState(1);
                    } else {
                        F9.o.p(abstractC3407a.f40724a.getContentType(), Long.valueOf(abstractC3407a.f40724a.getPersistentId()), true).i(p502yh.a.a()).j(new A6.e(abstractC3407a, 2), Fh.a.f4432e);
                    }
                }
                break;
            default:
                ((LibraryPrimaryViewModel) obj2).lambda$refresh$0((SVMediaError) obj);
                break;
        }
    }

    @Override // p412u2.f
    public boolean b() {
        int i10 = MainActivity.f40503n1;
        MainActivity mainActivity = (MainActivity) this.f8664b;
        return (mainActivity.i1().getIsInitializationComplete() || mainActivity.f40504b1) ? false : true;
    }

    @Override // p522zh.e
    public void d(Ih.e.b bVar) {
        ((p379s8.g) this.f8664b).f75477e = bVar;
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        rVar.G2(((C1391e1) this.f8664b).f8499c, i10);
    }

    @Override // p488y2.d
    public void onTouchExplorationStateChanged(boolean z10) {
        int i10 = SearchBar.f54928O0;
        ((SearchBar) this.f8664b).setFocusableInTouchMode(z10);
    }
}
