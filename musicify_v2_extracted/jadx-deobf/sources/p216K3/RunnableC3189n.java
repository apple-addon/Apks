package p216K3;

import android.util.Pair;
import androidx.media3.exoplayer.C9200c;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.utils.C9559c;
import com.apple.android.music.common.C11909g;
import com.apple.android.music.library.fragments.C12621F;
import com.apple.android.music.library.fragments.C12622G;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p047C3.C0519d0;
import p174I3.C2214e;
import p279N5.C3870Z;
import p600d9.C18069d;
import p600d9.C18070e;
import p638f9.C18422a;
import p670h9.C18889d;
import p691i9.C19131c;
import p829q8.C22245W2;

/* JADX INFO: renamed from: K3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3189n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10529a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10530b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10531c;

    public /* synthetic */ RunnableC3189n(Object obj, int i10, Object obj2) {
        this.f10529a = i10;
        this.f10530b = obj;
        this.f10531c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f10531c;
        Object obj2 = this.f10530b;
        switch (this.f10529a) {
            case 0:
                C3192q c3192q = (C3192q) obj2;
                c3192q.getClass();
                int i10 = C0519d0.f1713a;
                C9200c c9200c = C9200c.this;
                c9200c.getClass();
                c9200c.f32213s.mo3897g((C2214e) obj);
                break;
            case 1:
                String string = ((UUID) obj).toString();
                C19981l.m26524f(string, "toString(...)");
                C9559c.m13948a((C3870Z) obj2, string);
                break;
            default:
                C12622G c12622g = (C12622G) obj2;
                if (c12622g.isAdded()) {
                    Pair pair = (Pair) obj;
                    c12622g.f44981a = (List) pair.second;
                    ArrayList<LibrarySections> arrayList = new ArrayList(((List) pair.first).size());
                    for (Pair pair2 : (List) pair.first) {
                        Object obj3 = pair2.second;
                        if (obj3 != null) {
                            ((LibrarySections) pair2.first).setEnabled(((Boolean) obj3).booleanValue());
                        }
                        arrayList.add((LibrarySections) pair2.first);
                    }
                    c12622g.f44983c = new ArrayList(arrayList.size());
                    for (LibrarySections librarySections : arrayList) {
                        c12622g.f44983c.add(new C12621F(c12622g.getString(librarySections.getTitleResourceId()), c12622g.getContext().getDrawable(librarySections.getIconResource()), librarySections));
                    }
                    ArrayList arrayList2 = c12622g.f44983c;
                    c12622g.f44983c = arrayList2;
                    c12622g.f44984d = new C18422a(arrayList2);
                    C11909g c11909g = new C11909g();
                    c12622g.f44989j = c11909g;
                    c11909g.f42813c = new ArrayList(Arrays.asList(c12622g.f44984d));
                    C19131c c19131c = new C19131c();
                    c19131c.f43899b = c12622g.f44989j;
                    C18069d c18069d = new C18069d(c12622g.getActivity(), c12622g.f44989j, c19131c);
                    c18069d.mo10767B(true);
                    c18069d.f28611l = new C22245W2();
                    c18069d.m10771z(new C18889d(c12622g.getContext(), c12622g.f44989j, LibraryState.LIBRARY_EDIT_CATEGORIES, null));
                    c18069d.f58178t = c12622g;
                    C9447p c9447p = new C9447p(new C18070e(c18069d));
                    c12622g.f44988h = c9447p;
                    c9447p.m13752i(c12622g.f44987g);
                    RecyclerView recyclerView = c12622g.f44987g;
                    c12622g.getContext();
                    recyclerView.setLayoutManager(new LinearLayoutManager(1));
                    c12622g.f44987g.setAdapter(c18069d);
                    break;
                }
                break;
        }
    }
}
