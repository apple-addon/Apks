package p196J4;

import android.os.RemoteException;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.google.android.material.search.SearchBar;
import p006A6.C0079e;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25919e;
import p118F9.C1369o;
import p126Fh.C1434a;
import p188Ih.C2407e;
import p870s8.C23125g;
import p889u2.InterfaceC23407f;
import p965y2.InterfaceC25275d;
import p979yh.C25431a;

/* JADX INFO: renamed from: J4.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2729k0 implements C2694e1.c, InterfaceC0873e, InterfaceC23407f, InterfaceC25919e, InterfaceC25275d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8762a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8763b;

    public /* synthetic */ C2729k0(Object obj, int i10) {
        this.f8762a = i10;
        this.f8763b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f8763b;
        switch (this.f8762a) {
            case 1:
                C10530b c10530b = (C10530b) obj;
                int i10 = AbstractC11598a.f41912k;
                AbstractC11598a abstractC11598a = (AbstractC11598a) obj2;
                if (c10530b == null || c10530b.m15175b()) {
                    abstractC11598a.setState(1);
                } else {
                    CollectionItemView collectionItemView = (CollectionItemView) c10530b.m15174a();
                    collectionItemView.setInLibrary(true);
                    abstractC11598a.f41913a.uniteDataFrom((BaseContentItem) collectionItemView);
                    if (!C1369o.m2320q(abstractC11598a.f41913a.getContentType())) {
                        abstractC11598a.setState(1);
                    } else {
                        C1369o.m2319p(abstractC11598a.f41913a.getContentType(), Long.valueOf(abstractC11598a.f41913a.getPersistentId()), true).m32294i(C25431a.m31570a()).m32295j(new C0079e(abstractC11598a, 2), C1434a.f4452e);
                    }
                }
                break;
            default:
                ((LibraryPrimaryViewModel) obj2).lambda$refresh$0((SVMediaError) obj);
                break;
        }
    }

    @Override // p889u2.InterfaceC23407f
    /* JADX INFO: renamed from: b */
    public boolean mo2295b() {
        int i10 = MainActivity.f41689n1;
        MainActivity mainActivity = (MainActivity) this.f8763b;
        return (mainActivity.m15797i1().getIsInitializationComplete() || mainActivity.f41690b1) ? false : true;
    }

    @Override // p1000zh.InterfaceC25919e
    /* JADX INFO: renamed from: d */
    public void mo217d(C2407e.b bVar) {
        ((C23125g) this.f8763b).f77208e = bVar;
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4394G2(((C2694e1) this.f8763b).f8594c, i10);
    }

    @Override // p965y2.InterfaceC25275d
    public void onTouchExplorationStateChanged(boolean z10) {
        int i10 = SearchBar.f56390O0;
        ((SearchBar) this.f8763b).setFocusableInTouchMode(z10);
    }
}
