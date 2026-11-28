package K3;

import C3.d0;
import I3.C1284e;
import N5.Z;
import android.util.Pair;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.C3466g;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import p338q8.W2;

/* JADX INFO: renamed from: K3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1611n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10412c;

    public /* synthetic */ RunnableC1611n(Object obj, int i10, Object obj2) {
        this.f10410a = i10;
        this.f10411b = obj;
        this.f10412c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f10412c;
        Object obj2 = this.f10411b;
        switch (this.f10410a) {
            case 0:
                C1614q c1614q = (C1614q) obj2;
                c1614q.getClass();
                int i10 = d0.f1720a;
                androidx.media3.exoplayer.c cVar = androidx.media3.exoplayer.c.this;
                cVar.getClass();
                cVar.f31743s.g((C1284e) obj);
                break;
            case 1:
                String string = ((UUID) obj).toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                androidx.work.impl.utils.c.a((Z) obj2, string);
                break;
            default:
                com.apple.android.music.library.fragments.G g10 = (com.apple.android.music.library.fragments.G) obj2;
                if (g10.isAdded()) {
                    Pair pair = (Pair) obj;
                    g10.f43755a = (List) pair.second;
                    ArrayList<LibrarySections> arrayList = new ArrayList(((List) pair.first).size());
                    for (Pair pair2 : (List) pair.first) {
                        Object obj3 = pair2.second;
                        if (obj3 != null) {
                            ((LibrarySections) pair2.first).setEnabled(((Boolean) obj3).booleanValue());
                        }
                        arrayList.add((LibrarySections) pair2.first);
                    }
                    g10.f43757c = new ArrayList(arrayList.size());
                    for (LibrarySections librarySections : arrayList) {
                        g10.f43757c.add(new com.apple.android.music.library.fragments.F(g10.getString(librarySections.getTitleResourceId()), g10.getContext().getDrawable(librarySections.getIconResource()), librarySections));
                    }
                    ArrayList arrayList2 = g10.f43757c;
                    g10.f43757c = arrayList2;
                    g10.f43758d = new p120f9.a(arrayList2);
                    C3466g c3466g = new C3466g();
                    g10.f43763j = c3466g;
                    c3466g.f41620c = new ArrayList(Arrays.asList(g10.f43758d));
                    p181i9.c cVar2 = new p181i9.c();
                    cVar2.f42693b = g10.f43763j;
                    p077d9.d dVar = new p077d9.d(g10.getActivity(), g10.f43763j, cVar2);
                    dVar.B(true);
                    dVar.l = new W2();
                    dVar.z(new h9.d(g10.getContext(), g10.f43763j, LibraryState.LIBRARY_EDIT_CATEGORIES, null));
                    dVar.f56674t = g10;
                    androidx.recyclerview.widget.p pVar = new androidx.recyclerview.widget.p(new p077d9.e(dVar));
                    g10.f43762h = pVar;
                    pVar.i(g10.f43761g);
                    RecyclerView recyclerView = g10.f43761g;
                    g10.getContext();
                    recyclerView.setLayoutManager(new LinearLayoutManager(1));
                    g10.f43761g.setAdapter(dVar);
                    break;
                }
                break;
        }
    }
}
