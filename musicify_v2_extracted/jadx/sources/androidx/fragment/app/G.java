package androidx.fragment.app;

import H.C1151a;
import I3.C1283d;
import J4.C1480w1;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p468x2.InterfaceC6764h;
import p468x2.InterfaceC6767k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p152h.h f30867B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public p152h.h f30868C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public p152h.h f30869D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f30871F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f30872G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f30873H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f30874I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f30875J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public ArrayList<C2853a> f30876K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ArrayList<Boolean> f30877L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ArrayList<ComponentCallbacksC2867o> f30878M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public J f30879N;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30882b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<C2853a> f30884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<ComponentCallbacksC2867o> f30885e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p089e.y f30887g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<p> f30892m;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AbstractC2876y<?> f30901v;
    public AbstractC2873v w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ComponentCallbacksC2867o f30902x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ComponentCallbacksC2867o f30903y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<q> f30881a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q f30883c = new Q();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LayoutInflaterFactory2C2877z f30886f = new LayoutInflaterFactory2C2877z(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f30888h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f30889i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map<String, C2855c> f30890j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map<String, Bundle> f30891k = Collections.synchronizedMap(new HashMap());
    public final Map<String, o> l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final A f30893n = new A(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList<K> f30894o = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final B f30895p = new p448w2.a() { // from class: androidx.fragment.app.B
        @Override // p448w2.a
        public final void accept(Object obj) {
            Configuration configuration = (Configuration) obj;
            G g10 = this.f30852a;
            if (g10.O()) {
                g10.i(false, configuration);
            }
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C f30896q = new p448w2.a() { // from class: androidx.fragment.app.C
        @Override // p448w2.a
        public final void accept(Object obj) {
            Integer num = (Integer) obj;
            G g10 = this.f30853a;
            if (g10.O() && num.intValue() == 80) {
                g10.m(false);
            }
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final D f30897r = new p448w2.a() { // from class: androidx.fragment.app.D
        @Override // p448w2.a
        public final void accept(Object obj) {
            p215k2.h hVar = (p215k2.h) obj;
            G g10 = this.f30854a;
            if (g10.O()) {
                g10.n(hVar.f61765a, false);
            }
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final E f30898s = new p448w2.a() { // from class: androidx.fragment.app.E
        @Override // p448w2.a
        public final void accept(Object obj) {
            p215k2.u uVar = (p215k2.u) obj;
            G g10 = this.f30860a;
            if (g10.O()) {
                g10.s(uVar.f61836a, false);
            }
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c f30899t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f30900u = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final d f30904z = new d();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final e f30866A = new e();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ArrayDeque<n> f30870E = new ArrayDeque<>();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final f f30880O = new f();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p152h.b<Map<String, Boolean>> {
        public a() {
        }

        @Override // p152h.b
        @SuppressLint({"SyntheticAccessor"})
        public final void c(Map<String, Boolean> map) {
            Map<String, Boolean> map2 = map;
            String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            G g10 = G.this;
            n nVarPollFirst = g10.f30870E.pollFirst();
            if (nVarPollFirst == null) {
                return;
            }
            ComponentCallbacksC2867o componentCallbacksC2867oC = g10.f30883c.c(nVarPollFirst.f30917a);
            if (componentCallbacksC2867oC == null) {
                return;
            }
            componentCallbacksC2867oC.onRequestPermissionsResult(nVarPollFirst.f30918b, strArr, iArr);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends p089e.t {
        public b() {
            super(false);
        }

        @Override // p089e.t
        public final void b() {
            G g10 = G.this;
            g10.y(true);
            if (g10.f30888h.f57039a) {
                g10.U();
            } else {
                g10.f30887g.d();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements InterfaceC6767k {
        public c() {
        }

        @Override // p468x2.InterfaceC6767k
        public final void a(Menu menu) {
            G.this.q(menu);
        }

        @Override // p468x2.InterfaceC6767k
        public final void b(Menu menu) {
            G.this.t(menu);
        }

        @Override // p468x2.InterfaceC6767k
        public final boolean c(MenuItem menuItem) {
            return G.this.p(menuItem);
        }

        @Override // p468x2.InterfaceC6767k
        public final void d(Menu menu, MenuInflater menuInflater) {
            G.this.k(menu, menuInflater);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends C2875x {
        public d() {
        }

        @Override // androidx.fragment.app.C2875x
        public final ComponentCallbacksC2867o a(String str) {
            return ComponentCallbacksC2867o.instantiate(G.this.f30901v.f31160b, str, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements e0 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            G.this.y(true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements androidx.lifecycle.A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f30910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ M f30911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC2922u f30912c;

        public g(String str, M m10, AbstractC2922u abstractC2922u) {
            this.f30910a = str;
            this.f30911b = m10;
            this.f30912c = abstractC2922u;
        }

        @Override // androidx.lifecycle.A
        public final void i(androidx.lifecycle.C c10, AbstractC2922u.a aVar) {
            Bundle bundle;
            AbstractC2922u.a aVar2 = AbstractC2922u.a.ON_START;
            G g10 = G.this;
            String str = this.f30910a;
            if (aVar == aVar2 && (bundle = g10.f30891k.get(str)) != null) {
                this.f30911b.b(str, bundle);
                g10.f30891k.remove(str);
                G.M(2);
            }
            if (aVar == AbstractC2922u.a.ON_DESTROY) {
                this.f30912c.d(this);
                g10.l.remove(str);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements K {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ComponentCallbacksC2867o f30914a;

        public h(ComponentCallbacksC2867o componentCallbacksC2867o) {
            this.f30914a = componentCallbacksC2867o;
        }

        @Override // androidx.fragment.app.K
        public final void b(G g10, ComponentCallbacksC2867o componentCallbacksC2867o) {
            this.f30914a.onAttachFragment(componentCallbacksC2867o);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i implements p152h.b<p152h.a> {
        public i() {
        }

        @Override // p152h.b
        public final void c(p152h.a aVar) {
            p152h.a aVar2 = aVar;
            G g10 = G.this;
            n nVarPollLast = g10.f30870E.pollLast();
            if (nVarPollLast == null) {
                return;
            }
            ComponentCallbacksC2867o componentCallbacksC2867oC = g10.f30883c.c(nVarPollLast.f30917a);
            if (componentCallbacksC2867oC == null) {
                return;
            }
            componentCallbacksC2867oC.onActivityResult(nVarPollLast.f30918b, aVar2.f58945a, aVar2.f58946b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j implements p152h.b<p152h.a> {
        public j() {
        }

        @Override // p152h.b
        public final void c(p152h.a aVar) {
            p152h.a aVar2 = aVar;
            G g10 = G.this;
            n nVarPollFirst = g10.f30870E.pollFirst();
            if (nVarPollFirst == null) {
                return;
            }
            ComponentCallbacksC2867o componentCallbacksC2867oC = g10.f30883c.c(nVarPollFirst.f30917a);
            if (componentCallbacksC2867oC == null) {
                return;
            }
            componentCallbacksC2867oC.onActivityResult(nVarPollFirst.f30918b, aVar2.f58945a, aVar2.f58946b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface k {
        int getId();

        String getName();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends p171i.a<p152h.j, p152h.a> {
        @Override // p171i.a
        public final Intent a(Context context, p152h.j jVar) {
            Bundle bundleExtra;
            p152h.j jVar2 = jVar;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = jVar2.f58970b;
            if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    IntentSender intentSender = jVar2.f58969a;
                    kotlin.jvm.internal.l.g(intentSender, "intentSender");
                    jVar2 = new p152h.j(intentSender, null, jVar2.f58971c, jVar2.f58972d);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", jVar2);
            if (G.M(2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // p171i.a
        public final p152h.a c(int i10, Intent intent) {
            return new p152h.a(i10, intent);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class n implements Parcelable {
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f30917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30918b;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<n> {
            @Override // android.os.Parcelable.Creator
            public final n createFromParcel(Parcel parcel) {
                n nVar = new n();
                nVar.f30917a = parcel.readString();
                nVar.f30918b = parcel.readInt();
                return nVar;
            }

            @Override // android.os.Parcelable.Creator
            public final n[] newArray(int i10) {
                return new n[i10];
            }
        }

        public n(String str, int i10) {
            this.f30917a = str;
            this.f30918b = i10;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f30917a);
            parcel.writeInt(this.f30918b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class o implements M {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2922u f30919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final M f30920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final g f30921c;

        public o(AbstractC2922u abstractC2922u, M m10, g gVar) {
            this.f30919a = abstractC2922u;
            this.f30920b = m10;
            this.f30921c = gVar;
        }

        @Override // androidx.fragment.app.M
        public final void b(String str, Bundle bundle) {
            this.f30920b.b(str, bundle);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface q {
        boolean a(ArrayList<C2853a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class r implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f30922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30924c;

        public r(String str, int i10, int i11) {
            this.f30922a = str;
            this.f30923b = i10;
            this.f30924c = i11;
        }

        @Override // androidx.fragment.app.G.q
        public final boolean a(ArrayList<C2853a> arrayList, ArrayList<Boolean> arrayList2) {
            ComponentCallbacksC2867o componentCallbacksC2867o = G.this.f30903y;
            if (componentCallbacksC2867o == null || this.f30923b >= 0 || this.f30922a != null || !componentCallbacksC2867o.getChildFragmentManager().V(-1, 0)) {
                return G.this.W(arrayList, arrayList2, this.f30922a, this.f30923b, this.f30924c);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class s implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f30926a;

        public s(String str) {
            this.f30926a = str;
        }

        @Override // androidx.fragment.app.G.q
        public final boolean a(ArrayList<C2853a> arrayList, ArrayList<Boolean> arrayList2) {
            G g10 = G.this;
            C2855c c2855cRemove = g10.f30890j.remove(this.f30926a);
            boolean z10 = false;
            if (c2855cRemove == null) {
                return false;
            }
            HashMap map = new HashMap();
            for (C2853a c2853a : arrayList) {
                if (c2853a.f31030u) {
                    Iterator<S.a> it = c2853a.f30979a.iterator();
                    while (it.hasNext()) {
                        ComponentCallbacksC2867o componentCallbacksC2867o = it.next().f30996b;
                        if (componentCallbacksC2867o != null) {
                            map.put(componentCallbacksC2867o.mWho, componentCallbacksC2867o);
                        }
                    }
                }
            }
            ArrayList<String> arrayList3 = c2855cRemove.f31045a;
            HashMap map2 = new HashMap(arrayList3.size());
            for (String str : arrayList3) {
                ComponentCallbacksC2867o componentCallbacksC2867o2 = (ComponentCallbacksC2867o) map.get(str);
                if (componentCallbacksC2867o2 != null) {
                    map2.put(componentCallbacksC2867o2.mWho, componentCallbacksC2867o2);
                } else {
                    Bundle bundleI = g10.f30883c.i(str, null);
                    if (bundleI != null) {
                        ClassLoader classLoader = g10.f30901v.f31160b.getClassLoader();
                        ComponentCallbacksC2867o componentCallbacksC2867oA = ((N) bundleI.getParcelable("state")).a(g10.K(), classLoader);
                        componentCallbacksC2867oA.mSavedFragmentState = bundleI;
                        if (bundleI.getBundle("savedInstanceState") == null) {
                            componentCallbacksC2867oA.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                        }
                        Bundle bundle = bundleI.getBundle("arguments");
                        if (bundle != null) {
                            bundle.setClassLoader(classLoader);
                        }
                        componentCallbacksC2867oA.setArguments(bundle);
                        map2.put(componentCallbacksC2867oA.mWho, componentCallbacksC2867oA);
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (C2854b c2854b : c2855cRemove.f31046b) {
                c2854b.getClass();
                C2853a c2853a2 = new C2853a(g10);
                c2854b.a(c2853a2);
                int i10 = 0;
                while (true) {
                    ArrayList<String> arrayList5 = c2854b.f31033b;
                    if (i10 < arrayList5.size()) {
                        String str2 = arrayList5.get(i10);
                        if (str2 != null) {
                            ComponentCallbacksC2867o componentCallbacksC2867o3 = (ComponentCallbacksC2867o) map2.get(str2);
                            if (componentCallbacksC2867o3 == null) {
                                throw new IllegalStateException(C1283d.e(new StringBuilder("Restoring FragmentTransaction "), c2854b.f31037f, " failed due to missing saved state for Fragment (", str2, ")"));
                            }
                            c2853a2.f30979a.get(i10).f30996b = componentCallbacksC2867o3;
                        }
                        i10++;
                    }
                }
                arrayList4.add(c2853a2);
            }
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                ((C2853a) it2.next()).a(arrayList, arrayList2);
                z10 = true;
            }
            return z10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class t implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f30928a;

        public t(String str) {
            this.f30928a = str;
        }

        @Override // androidx.fragment.app.G.q
        public final boolean a(ArrayList<C2853a> arrayList, ArrayList<Boolean> arrayList2) throws Throwable {
            int i10;
            G g10 = G.this;
            String str = this.f30928a;
            byte b10 = -1;
            int iC = g10.C(-1, str, true);
            if (iC < 0) {
                return false;
            }
            int i11 = iC;
            while (true) {
                Throwable th2 = null;
                if (i11 < g10.f30884d.size()) {
                    C2853a c2853a = g10.f30884d.get(i11);
                    if (!c2853a.f30993p) {
                        g10.l0(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + c2853a + " that did not use setReorderingAllowed(true)."));
                        throw null;
                    }
                    i11++;
                } else {
                    HashSet hashSet = new HashSet();
                    int i12 = iC;
                    while (true) {
                        int i13 = 8;
                        int i14 = 2;
                        if (i12 >= g10.f30884d.size()) {
                            Throwable th3 = th2;
                            ArrayDeque arrayDeque = new ArrayDeque(hashSet);
                            while (!arrayDeque.isEmpty()) {
                                ComponentCallbacksC2867o componentCallbacksC2867o = (ComponentCallbacksC2867o) arrayDeque.removeFirst();
                                if (componentCallbacksC2867o.mRetainInstance) {
                                    StringBuilder sbH = C1151a.h("saveBackStack(\"", str, "\") must not contain retained fragments. Found ");
                                    sbH.append(hashSet.contains(componentCallbacksC2867o) ? "direct reference to retained " : "retained child ");
                                    sbH.append("fragment ");
                                    sbH.append(componentCallbacksC2867o);
                                    g10.l0(new IllegalArgumentException(sbH.toString()));
                                    throw th3;
                                }
                                for (ComponentCallbacksC2867o componentCallbacksC2867o2 : componentCallbacksC2867o.mChildFragmentManager.f30883c.e()) {
                                    if (componentCallbacksC2867o2 != null) {
                                        arrayDeque.addLast(componentCallbacksC2867o2);
                                    }
                                }
                            }
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                arrayList3.add(((ComponentCallbacksC2867o) it.next()).mWho);
                            }
                            ArrayList arrayList4 = new ArrayList(g10.f30884d.size() - iC);
                            for (int i15 = iC; i15 < g10.f30884d.size(); i15++) {
                                arrayList4.add(th3);
                            }
                            C2855c c2855c = new C2855c(arrayList3, arrayList4);
                            int size = g10.f30884d.size() - 1;
                            while (size >= iC) {
                                C2853a c2853aRemove = g10.f30884d.remove(size);
                                C2853a c2853a2 = new C2853a(c2853aRemove);
                                ArrayList<S.a> arrayList5 = c2853a2.f30979a;
                                int size2 = arrayList5.size() - 1;
                                while (size2 >= 0) {
                                    S.a aVar = arrayList5.get(size2);
                                    if (aVar.f30997c) {
                                        if (aVar.f30995a == i13) {
                                            aVar.f30997c = false;
                                            arrayList5.remove(size2 - 1);
                                            size2--;
                                        } else {
                                            int i16 = aVar.f30996b.mContainerId;
                                            aVar.f30995a = i14;
                                            aVar.f30997c = false;
                                            for (int i17 = size2 - 1; i17 >= 0; i17--) {
                                                S.a aVar2 = arrayList5.get(i17);
                                                if (aVar2.f30997c && aVar2.f30996b.mContainerId == i16) {
                                                    arrayList5.remove(i17);
                                                    size2--;
                                                }
                                            }
                                        }
                                    }
                                    size2--;
                                    i13 = 8;
                                    i14 = 2;
                                }
                                arrayList4.set(size - iC, new C2854b(c2853a2));
                                c2853aRemove.f31030u = true;
                                arrayList.add(c2853aRemove);
                                arrayList2.add(Boolean.TRUE);
                                size--;
                                i13 = 8;
                                i14 = 2;
                            }
                            g10.f30890j.put(str, c2855c);
                            return true;
                        }
                        C2853a c2853a3 = g10.f30884d.get(i12);
                        HashSet hashSet2 = new HashSet();
                        HashSet hashSet3 = new HashSet();
                        for (S.a aVar3 : c2853a3.f30979a) {
                            b10 = b10;
                            ComponentCallbacksC2867o componentCallbacksC2867o3 = aVar3.f30996b;
                            if (componentCallbacksC2867o3 != null) {
                                Throwable th4 = th2;
                                if (!aVar3.f30997c || (i10 = aVar3.f30995a) == 1 || i10 == 2 || i10 == 8) {
                                    hashSet.add(componentCallbacksC2867o3);
                                    hashSet2.add(componentCallbacksC2867o3);
                                }
                                int i18 = aVar3.f30995a;
                                if (i18 == 1 || i18 == 2) {
                                    hashSet3.add(componentCallbacksC2867o3);
                                }
                                th2 = th4;
                            }
                        }
                        byte b11 = b10;
                        Throwable th5 = th2;
                        hashSet2.removeAll(hashSet3);
                        if (!hashSet2.isEmpty()) {
                            StringBuilder sbH2 = C1151a.h("saveBackStack(\"", str, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                            sbH2.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                            sbH2.append(" in ");
                            sbH2.append(c2853a3);
                            sbH2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                            g10.l0(new IllegalArgumentException(sbH2.toString()));
                            throw th5;
                        }
                        i12++;
                        b10 = b11;
                        th2 = th5;
                    }
                }
            }
        }
    }

    public static ComponentCallbacksC2867o F(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            ComponentCallbacksC2867o componentCallbacksC2867o = tag instanceof ComponentCallbacksC2867o ? (ComponentCallbacksC2867o) tag : null;
            if (componentCallbacksC2867o != null) {
                return componentCallbacksC2867o;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static boolean M(int i10) {
        return Log.isLoggable("FragmentManager", i10);
    }

    public static boolean N(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (componentCallbacksC2867o.mHasMenu && componentCallbacksC2867o.mMenuVisible) {
            return true;
        }
        boolean zN = false;
        for (ComponentCallbacksC2867o componentCallbacksC2867o2 : componentCallbacksC2867o.mChildFragmentManager.f30883c.e()) {
            if (componentCallbacksC2867o2 != null) {
                zN = N(componentCallbacksC2867o2);
            }
            if (zN) {
                return true;
            }
        }
        return false;
    }

    public static boolean P(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (componentCallbacksC2867o == null) {
            return true;
        }
        G g10 = componentCallbacksC2867o.mFragmentManager;
        return componentCallbacksC2867o.equals(g10.f30903y) && P(g10.f30902x);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0231 A[PHI: r13
      0x0231: PHI (r13v10 int) = (r13v9 int), (r13v11 int) binds: [B:100:0x0221, B:105:0x022d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    public final void A(ArrayList<C2853a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        ViewGroup viewGroup;
        ArrayList<p> arrayList3;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        boolean z12;
        int i15;
        boolean z13 = arrayList.get(i10).f30993p;
        ArrayList<ComponentCallbacksC2867o> arrayList4 = this.f30878M;
        if (arrayList4 == null) {
            this.f30878M = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        ArrayList<ComponentCallbacksC2867o> arrayList5 = this.f30878M;
        Q q2 = this.f30883c;
        arrayList5.addAll(q2.f());
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30903y;
        int i16 = i10;
        boolean z14 = false;
        while (true) {
            int i17 = 1;
            if (i16 >= i11) {
                boolean z15 = z13;
                boolean z16 = z14;
                this.f30878M.clear();
                if (!z15 && this.f30900u >= 1) {
                    for (int i18 = i10; i18 < i11; i18++) {
                        Iterator<S.a> it = arrayList.get(i18).f30979a.iterator();
                        while (it.hasNext()) {
                            ComponentCallbacksC2867o componentCallbacksC2867o2 = it.next().f30996b;
                            if (componentCallbacksC2867o2 != null && componentCallbacksC2867o2.mFragmentManager != null) {
                                q2.g(g(componentCallbacksC2867o2));
                            }
                        }
                    }
                }
                for (int i19 = i10; i19 < i11; i19++) {
                    C2853a c2853a = arrayList.get(i19);
                    if (arrayList2.get(i19).booleanValue()) {
                        c2853a.g(-1);
                        ArrayList<S.a> arrayList6 = c2853a.f30979a;
                        boolean z17 = true;
                        for (int size = arrayList6.size() - 1; size >= 0; size--) {
                            S.a aVar = arrayList6.get(size);
                            ComponentCallbacksC2867o componentCallbacksC2867o3 = aVar.f30996b;
                            if (componentCallbacksC2867o3 != null) {
                                componentCallbacksC2867o3.mBeingSaved = c2853a.f31030u;
                                componentCallbacksC2867o3.setPopDirection(z17);
                                int i20 = c2853a.f30984f;
                                int i21 = 8194;
                                int i22 = 4097;
                                if (i20 != 4097) {
                                    if (i20 != 8194) {
                                        i21 = 4100;
                                        i22 = 8197;
                                        if (i20 != 8197) {
                                            if (i20 == 4099) {
                                                i21 = 4099;
                                            } else if (i20 != 4100) {
                                                i21 = 0;
                                            } else {
                                                i21 = i22;
                                            }
                                        }
                                    } else {
                                        i21 = i22;
                                    }
                                }
                                componentCallbacksC2867o3.setNextTransition(i21);
                                componentCallbacksC2867o3.setSharedElementNames(c2853a.f30992o, c2853a.f30991n);
                            }
                            int i23 = aVar.f30995a;
                            G g10 = c2853a.f31027r;
                            switch (i23) {
                                case 1:
                                    componentCallbacksC2867o3.setAnimations(aVar.f30998d, aVar.f30999e, aVar.f31000f, aVar.f31001g);
                                    z17 = true;
                                    g10.f0(componentCallbacksC2867o3, true);
                                    g10.Z(componentCallbacksC2867o3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f30995a);
                                case 3:
                                    componentCallbacksC2867o3.setAnimations(aVar.f30998d, aVar.f30999e, aVar.f31000f, aVar.f31001g);
                                    g10.a(componentCallbacksC2867o3);
                                    z17 = true;
                                    break;
                                case 4:
                                    componentCallbacksC2867o3.setAnimations(aVar.f30998d, aVar.f30999e, aVar.f31000f, aVar.f31001g);
                                    g10.getClass();
                                    if (M(2)) {
                                        Objects.toString(componentCallbacksC2867o3);
                                    }
                                    if (componentCallbacksC2867o3.mHidden) {
                                        componentCallbacksC2867o3.mHidden = false;
                                        componentCallbacksC2867o3.mHiddenChanged = !componentCallbacksC2867o3.mHiddenChanged;
                                    }
                                    z17 = true;
                                    break;
                                case 5:
                                    componentCallbacksC2867o3.setAnimations(aVar.f30998d, aVar.f30999e, aVar.f31000f, aVar.f31001g);
                                    g10.f0(componentCallbacksC2867o3, true);
                                    if (M(2)) {
                                        Objects.toString(componentCallbacksC2867o3);
                                    }
                                    if (!componentCallbacksC2867o3.mHidden) {
                                        componentCallbacksC2867o3.mHidden = true;
                                        componentCallbacksC2867o3.mHiddenChanged = !componentCallbacksC2867o3.mHiddenChanged;
                                        g10.k0(componentCallbacksC2867o3);
                                    }
                                    z17 = true;
                                    break;
                                case 6:
                                    componentCallbacksC2867o3.setAnimations(aVar.f30998d, aVar.f30999e, aVar.f31000f, aVar.f31001g);
                                    g10.d(componentCallbacksC2867o3);
                                    z17 = true;
                                    break;
                                case 7:
                                    componentCallbacksC2867o3.setAnimations(aVar.f30998d, aVar.f30999e, aVar.f31000f, aVar.f31001g);
                                    g10.f0(componentCallbacksC2867o3, true);
                                    g10.h(componentCallbacksC2867o3);
                                    z17 = true;
                                    break;
                                case 8:
                                    g10.j0(null);
                                    z17 = true;
                                    break;
                                case 9:
                                    g10.j0(componentCallbacksC2867o3);
                                    z17 = true;
                                    break;
                                case 10:
                                    g10.i0(componentCallbacksC2867o3, aVar.f31002h);
                                    z17 = true;
                                    break;
                            }
                        }
                    } else {
                        c2853a.g(1);
                        ArrayList<S.a> arrayList7 = c2853a.f30979a;
                        int size2 = arrayList7.size();
                        for (int i24 = 0; i24 < size2; i24++) {
                            S.a aVar2 = arrayList7.get(i24);
                            ComponentCallbacksC2867o componentCallbacksC2867o4 = aVar2.f30996b;
                            if (componentCallbacksC2867o4 != null) {
                                componentCallbacksC2867o4.mBeingSaved = c2853a.f31030u;
                                componentCallbacksC2867o4.setPopDirection(false);
                                componentCallbacksC2867o4.setNextTransition(c2853a.f30984f);
                                componentCallbacksC2867o4.setSharedElementNames(c2853a.f30991n, c2853a.f30992o);
                            }
                            int i25 = aVar2.f30995a;
                            G g11 = c2853a.f31027r;
                            switch (i25) {
                                case 1:
                                    componentCallbacksC2867o4.setAnimations(aVar2.f30998d, aVar2.f30999e, aVar2.f31000f, aVar2.f31001g);
                                    g11.f0(componentCallbacksC2867o4, false);
                                    g11.a(componentCallbacksC2867o4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar2.f30995a);
                                case 3:
                                    componentCallbacksC2867o4.setAnimations(aVar2.f30998d, aVar2.f30999e, aVar2.f31000f, aVar2.f31001g);
                                    g11.Z(componentCallbacksC2867o4);
                                    break;
                                case 4:
                                    componentCallbacksC2867o4.setAnimations(aVar2.f30998d, aVar2.f30999e, aVar2.f31000f, aVar2.f31001g);
                                    g11.getClass();
                                    if (M(2)) {
                                        Objects.toString(componentCallbacksC2867o4);
                                    }
                                    if (!componentCallbacksC2867o4.mHidden) {
                                        componentCallbacksC2867o4.mHidden = true;
                                        componentCallbacksC2867o4.mHiddenChanged = !componentCallbacksC2867o4.mHiddenChanged;
                                        g11.k0(componentCallbacksC2867o4);
                                    }
                                    break;
                                case 5:
                                    componentCallbacksC2867o4.setAnimations(aVar2.f30998d, aVar2.f30999e, aVar2.f31000f, aVar2.f31001g);
                                    g11.f0(componentCallbacksC2867o4, false);
                                    if (M(2)) {
                                        Objects.toString(componentCallbacksC2867o4);
                                    }
                                    if (componentCallbacksC2867o4.mHidden) {
                                        componentCallbacksC2867o4.mHidden = false;
                                        componentCallbacksC2867o4.mHiddenChanged = !componentCallbacksC2867o4.mHiddenChanged;
                                    }
                                    break;
                                case 6:
                                    componentCallbacksC2867o4.setAnimations(aVar2.f30998d, aVar2.f30999e, aVar2.f31000f, aVar2.f31001g);
                                    g11.h(componentCallbacksC2867o4);
                                    break;
                                case 7:
                                    componentCallbacksC2867o4.setAnimations(aVar2.f30998d, aVar2.f30999e, aVar2.f31000f, aVar2.f31001g);
                                    g11.f0(componentCallbacksC2867o4, false);
                                    g11.d(componentCallbacksC2867o4);
                                    break;
                                case 8:
                                    g11.j0(componentCallbacksC2867o4);
                                    break;
                                case 9:
                                    g11.j0(null);
                                    break;
                                case 10:
                                    g11.i0(componentCallbacksC2867o4, aVar2.f31003i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = arrayList2.get(i11 - 1).booleanValue();
                if (z16 && (arrayList3 = this.f30892m) != null && !arrayList3.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (C2853a c2853a2 : arrayList) {
                        HashSet hashSet = new HashSet();
                        for (int i26 = 0; i26 < c2853a2.f30979a.size(); i26++) {
                            ComponentCallbacksC2867o componentCallbacksC2867o5 = c2853a2.f30979a.get(i26).f30996b;
                            if (componentCallbacksC2867o5 != null && c2853a2.f30985g) {
                                hashSet.add(componentCallbacksC2867o5);
                            }
                        }
                        linkedHashSet.addAll(hashSet);
                    }
                    for (p pVar : this.f30892m) {
                        Iterator it2 = linkedHashSet.iterator();
                        while (it2.hasNext()) {
                            pVar.b((ComponentCallbacksC2867o) it2.next(), zBooleanValue);
                        }
                    }
                    for (p pVar2 : this.f30892m) {
                        Iterator it3 = linkedHashSet.iterator();
                        while (it3.hasNext()) {
                            pVar2.a((ComponentCallbacksC2867o) it3.next(), zBooleanValue);
                        }
                    }
                }
                for (int i27 = i10; i27 < i11; i27++) {
                    C2853a c2853a3 = arrayList.get(i27);
                    if (zBooleanValue) {
                        for (int size3 = c2853a3.f30979a.size() - 1; size3 >= 0; size3--) {
                            ComponentCallbacksC2867o componentCallbacksC2867o6 = c2853a3.f30979a.get(size3).f30996b;
                            if (componentCallbacksC2867o6 != null) {
                                g(componentCallbacksC2867o6).i();
                            }
                        }
                    } else {
                        Iterator<S.a> it4 = c2853a3.f30979a.iterator();
                        while (it4.hasNext()) {
                            ComponentCallbacksC2867o componentCallbacksC2867o7 = it4.next().f30996b;
                            if (componentCallbacksC2867o7 != null) {
                                g(componentCallbacksC2867o7).i();
                            }
                        }
                    }
                }
                R(this.f30900u, true);
                HashSet<d0> hashSet2 = new HashSet();
                for (int i28 = i10; i28 < i11; i28++) {
                    Iterator<S.a> it5 = arrayList.get(i28).f30979a.iterator();
                    while (it5.hasNext()) {
                        ComponentCallbacksC2867o componentCallbacksC2867o8 = it5.next().f30996b;
                        if (componentCallbacksC2867o8 != null && (viewGroup = componentCallbacksC2867o8.mContainer) != null) {
                            hashSet2.add(d0.f(viewGroup, this));
                        }
                    }
                }
                for (d0 d0Var : hashSet2) {
                    d0Var.f31055d = zBooleanValue;
                    d0Var.g();
                    d0Var.c();
                }
                for (int i29 = i10; i29 < i11; i29++) {
                    C2853a c2853a4 = arrayList.get(i29);
                    if (arrayList2.get(i29).booleanValue() && c2853a4.f31029t >= 0) {
                        c2853a4.f31029t = -1;
                    }
                    if (c2853a4.f30994q != null) {
                        for (int i30 = 0; i30 < c2853a4.f30994q.size(); i30++) {
                            c2853a4.f30994q.get(i30).run();
                        }
                        c2853a4.f30994q = null;
                    }
                }
                if (!z16 || this.f30892m == null) {
                    return;
                }
                for (int i31 = 0; i31 < this.f30892m.size(); i31++) {
                    this.f30892m.get(i31).c();
                }
                return;
            }
            C2853a c2853a5 = arrayList.get(i16);
            if (arrayList2.get(i16).booleanValue()) {
                z10 = z13;
                i12 = i16;
                z11 = z14;
                int i32 = 1;
                ArrayList<ComponentCallbacksC2867o> arrayList8 = this.f30878M;
                ArrayList<S.a> arrayList9 = c2853a5.f30979a;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    S.a aVar3 = arrayList9.get(size4);
                    int i33 = aVar3.f30995a;
                    if (i33 == i32) {
                        arrayList8.remove(aVar3.f30996b);
                    } else if (i33 != 3) {
                        switch (i33) {
                            case 6:
                                arrayList8.add(aVar3.f30996b);
                                break;
                            case 7:
                                arrayList8.remove(aVar3.f30996b);
                                break;
                            case 8:
                                componentCallbacksC2867o = null;
                                break;
                            case 9:
                                componentCallbacksC2867o = aVar3.f30996b;
                                break;
                            case 10:
                                aVar3.f31003i = aVar3.f31002h;
                                break;
                        }
                    } else {
                        arrayList8.add(aVar3.f30996b);
                    }
                    size4--;
                    i32 = 1;
                }
            } else {
                ArrayList<ComponentCallbacksC2867o> arrayList10 = this.f30878M;
                int i34 = 0;
                while (true) {
                    ArrayList<S.a> arrayList11 = c2853a5.f30979a;
                    if (i34 < arrayList11.size()) {
                        S.a aVar4 = arrayList11.get(i34);
                        int i35 = aVar4.f30995a;
                        if (i35 != i17) {
                            if (i35 != 2) {
                                if (i35 == 3 || i35 == 6) {
                                    z13 = z13;
                                    arrayList10.remove(aVar4.f30996b);
                                    ComponentCallbacksC2867o componentCallbacksC2867o9 = aVar4.f30996b;
                                    if (componentCallbacksC2867o9 == componentCallbacksC2867o) {
                                        arrayList11.add(i34, new S.a(componentCallbacksC2867o9, 9));
                                        i34++;
                                        i14 = i16;
                                        z12 = z14;
                                        i13 = 1;
                                        componentCallbacksC2867o = null;
                                    }
                                } else if (i35 == 7) {
                                    i13 = 1;
                                } else if (i35 != 8) {
                                    z13 = z13;
                                } else {
                                    z13 = z13;
                                    arrayList11.add(i34, new S.a(9, componentCallbacksC2867o, 0));
                                    aVar4.f30997c = true;
                                    i34++;
                                    componentCallbacksC2867o = aVar4.f30996b;
                                }
                                i14 = i16;
                                z12 = z14;
                                i13 = 1;
                            } else {
                                z13 = z13;
                                ComponentCallbacksC2867o componentCallbacksC2867o10 = aVar4.f30996b;
                                int i36 = componentCallbacksC2867o10.mContainerId;
                                int size5 = arrayList10.size() - 1;
                                boolean z18 = false;
                                while (size5 >= 0) {
                                    int i37 = i16;
                                    ComponentCallbacksC2867o componentCallbacksC2867o11 = arrayList10.get(size5);
                                    boolean z19 = z14;
                                    if (componentCallbacksC2867o11.mContainerId != i36) {
                                        i36 = i36;
                                    } else if (componentCallbacksC2867o11 == componentCallbacksC2867o10) {
                                        i36 = i36;
                                        z18 = true;
                                    } else {
                                        if (componentCallbacksC2867o11 == componentCallbacksC2867o) {
                                            i15 = 0;
                                            arrayList11.add(i34, new S.a(9, componentCallbacksC2867o11, 0));
                                            i34++;
                                            componentCallbacksC2867o = null;
                                        } else {
                                            i15 = 0;
                                        }
                                        S.a aVar5 = new S.a(3, componentCallbacksC2867o11, i15);
                                        aVar5.f30998d = aVar4.f30998d;
                                        aVar5.f31000f = aVar4.f31000f;
                                        aVar5.f30999e = aVar4.f30999e;
                                        aVar5.f31001g = aVar4.f31001g;
                                        arrayList11.add(i34, aVar5);
                                        arrayList10.remove(componentCallbacksC2867o11);
                                        i34++;
                                        componentCallbacksC2867o = componentCallbacksC2867o;
                                    }
                                    size5--;
                                    i36 = i36;
                                    z14 = z19;
                                    i16 = i37;
                                }
                                i14 = i16;
                                z12 = z14;
                                i13 = 1;
                                if (z18) {
                                    arrayList11.remove(i34);
                                    i34--;
                                } else {
                                    aVar4.f30995a = 1;
                                    aVar4.f30997c = true;
                                    arrayList10.add(componentCallbacksC2867o10);
                                }
                            }
                            i34 += i13;
                            i17 = i13;
                            z13 = z13;
                            z14 = z12;
                            i16 = i14;
                        } else {
                            i13 = i17;
                        }
                        i14 = i16;
                        z12 = z14;
                        arrayList10.add(aVar4.f30996b);
                        i34 += i13;
                        i17 = i13;
                        z13 = z13;
                        z14 = z12;
                        i16 = i14;
                    } else {
                        z10 = z13;
                        i12 = i16;
                        z11 = z14;
                    }
                }
            }
            z14 = z11 || c2853a5.f30985g;
            i16 = i12 + 1;
            z13 = z10;
        }
    }

    public final void B() {
        y(true);
        G();
    }

    public final int C(int i10, String str, boolean z10) {
        ArrayList<C2853a> arrayList = this.f30884d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f30884d.size() - 1;
        }
        int size = this.f30884d.size() - 1;
        while (size >= 0) {
            C2853a c2853a = this.f30884d.get(size);
            if ((str != null && str.equals(c2853a.f30987i)) || (i10 >= 0 && i10 == c2853a.f31029t)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f30884d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C2853a c2853a2 = this.f30884d.get(size - 1);
            if ((str == null || !str.equals(c2853a2.f30987i)) && (i10 < 0 || i10 != c2853a2.f31029t)) {
                break;
            }
            size--;
        }
        return size;
    }

    public final ComponentCallbacksC2867o D(int i10) {
        Q q2 = this.f30883c;
        ArrayList<ComponentCallbacksC2867o> arrayList = q2.f30975a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ComponentCallbacksC2867o componentCallbacksC2867o = arrayList.get(size);
            if (componentCallbacksC2867o != null && componentCallbacksC2867o.mFragmentId == i10) {
                return componentCallbacksC2867o;
            }
        }
        for (O o10 : q2.f30976b.values()) {
            if (o10 != null) {
                ComponentCallbacksC2867o componentCallbacksC2867o2 = o10.f30964c;
                if (componentCallbacksC2867o2.mFragmentId == i10) {
                    return componentCallbacksC2867o2;
                }
            }
        }
        return null;
    }

    public final ComponentCallbacksC2867o E(String str) {
        Q q2 = this.f30883c;
        if (str != null) {
            ArrayList<ComponentCallbacksC2867o> arrayList = q2.f30975a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ComponentCallbacksC2867o componentCallbacksC2867o = arrayList.get(size);
                if (componentCallbacksC2867o != null && str.equals(componentCallbacksC2867o.mTag)) {
                    return componentCallbacksC2867o;
                }
            }
        }
        if (str == null) {
            q2.getClass();
            return null;
        }
        for (O o10 : q2.f30976b.values()) {
            if (o10 != null) {
                ComponentCallbacksC2867o componentCallbacksC2867o2 = o10.f30964c;
                if (str.equals(componentCallbacksC2867o2.mTag)) {
                    return componentCallbacksC2867o2;
                }
            }
        }
        return null;
    }

    public final void G() {
        for (d0 d0Var : f()) {
            if (d0Var.f31056e) {
                M(2);
                d0Var.f31056e = false;
                d0Var.c();
            }
        }
    }

    public final int H() {
        ArrayList<C2853a> arrayList = this.f30884d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final ComponentCallbacksC2867o I(String str, Bundle bundle) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        ComponentCallbacksC2867o componentCallbacksC2867oB = this.f30883c.b(string);
        if (componentCallbacksC2867oB != null) {
            return componentCallbacksC2867oB;
        }
        l0(new IllegalStateException(C1480w1.d("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw null;
    }

    public final ViewGroup J(ComponentCallbacksC2867o componentCallbacksC2867o) {
        ViewGroup viewGroup = componentCallbacksC2867o.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (componentCallbacksC2867o.mContainerId <= 0 || !this.w.f()) {
            return null;
        }
        View viewC = this.w.c(componentCallbacksC2867o.mContainerId);
        if (viewC instanceof ViewGroup) {
            return (ViewGroup) viewC;
        }
        return null;
    }

    public final C2875x K() {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30902x;
        return componentCallbacksC2867o != null ? componentCallbacksC2867o.mFragmentManager.K() : this.f30904z;
    }

    public final e0 L() {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30902x;
        return componentCallbacksC2867o != null ? componentCallbacksC2867o.mFragmentManager.L() : this.f30866A;
    }

    public final boolean O() {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30902x;
        if (componentCallbacksC2867o == null) {
            return true;
        }
        return componentCallbacksC2867o.isAdded() && this.f30902x.getParentFragmentManager().O();
    }

    public final boolean Q() {
        return this.f30872G || this.f30873H;
    }

    public final void R(int i10, boolean z10) {
        HashMap<String, O> map;
        AbstractC2876y<?> abstractC2876y;
        if (this.f30901v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f30900u) {
            this.f30900u = i10;
            Q q2 = this.f30883c;
            Iterator<ComponentCallbacksC2867o> it = q2.f30975a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = q2.f30976b;
                if (!zHasNext) {
                    break;
                }
                O o10 = map.get(it.next().mWho);
                if (o10 != null) {
                    o10.i();
                }
            }
            for (O o11 : map.values()) {
                if (o11 != null) {
                    o11.i();
                    ComponentCallbacksC2867o componentCallbacksC2867o = o11.f30964c;
                    if (componentCallbacksC2867o.mRemoving && !componentCallbacksC2867o.isInBackStack()) {
                        if (componentCallbacksC2867o.mBeingSaved && !q2.f30977c.containsKey(componentCallbacksC2867o.mWho)) {
                            q2.i(componentCallbacksC2867o.mWho, o11.l());
                        }
                        q2.h(o11);
                    }
                }
            }
            for (O o12 : q2.d()) {
                ComponentCallbacksC2867o componentCallbacksC2867o2 = o12.f30964c;
                if (componentCallbacksC2867o2.mDeferStart) {
                    if (this.f30882b) {
                        this.f30875J = true;
                    } else {
                        componentCallbacksC2867o2.mDeferStart = false;
                        o12.i();
                    }
                }
            }
            if (this.f30871F && (abstractC2876y = this.f30901v) != null && this.f30900u == 7) {
                abstractC2876y.l();
                this.f30871F = false;
            }
        }
    }

    public final void S() {
        if (this.f30901v == null) {
            return;
        }
        this.f30872G = false;
        this.f30873H = false;
        this.f30879N.f30944f = false;
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null) {
                componentCallbacksC2867o.noteStateNotSaved();
            }
        }
    }

    public final void T() {
        w(new r(null, -1, 0), false);
    }

    public final boolean U() {
        return V(-1, 0);
    }

    public final boolean V(int i10, int i11) {
        y(false);
        x(true);
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30903y;
        if (componentCallbacksC2867o != null && i10 < 0 && componentCallbacksC2867o.getChildFragmentManager().U()) {
            return true;
        }
        boolean zW = W(this.f30876K, this.f30877L, null, i10, i11);
        if (zW) {
            this.f30882b = true;
            try {
                a0(this.f30876K, this.f30877L);
                e();
            } catch (Throwable th2) {
                e();
                throw th2;
            }
        }
        m0();
        boolean z10 = this.f30875J;
        Q q2 = this.f30883c;
        if (z10) {
            this.f30875J = false;
            for (O o10 : q2.d()) {
                ComponentCallbacksC2867o componentCallbacksC2867o2 = o10.f30964c;
                if (componentCallbacksC2867o2.mDeferStart) {
                    if (this.f30882b) {
                        this.f30875J = true;
                    } else {
                        componentCallbacksC2867o2.mDeferStart = false;
                        o10.i();
                    }
                }
            }
        }
        q2.f30976b.values().removeAll(Collections.singleton(null));
        return zW;
    }

    public final boolean W(ArrayList<C2853a> arrayList, ArrayList<Boolean> arrayList2, String str, int i10, int i11) {
        int iC = C(i10, str, (i11 & 1) != 0);
        if (iC < 0) {
            return false;
        }
        for (int size = this.f30884d.size() - 1; size >= iC; size--) {
            arrayList.add(this.f30884d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void X(Bundle bundle, ComponentCallbacksC2867o componentCallbacksC2867o, String str) {
        if (componentCallbacksC2867o.mFragmentManager == this) {
            bundle.putString(str, componentCallbacksC2867o.mWho);
        } else {
            l0(new IllegalStateException(A.b.d("Fragment ", componentCallbacksC2867o, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void Y(m mVar, boolean z10) {
        this.f30893n.f30848a.add(new A.a(mVar, z10));
    }

    public final void Z(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (M(2)) {
            Objects.toString(componentCallbacksC2867o);
        }
        boolean zIsInBackStack = componentCallbacksC2867o.isInBackStack();
        if (componentCallbacksC2867o.mDetached && zIsInBackStack) {
            return;
        }
        Q q2 = this.f30883c;
        synchronized (q2.f30975a) {
            q2.f30975a.remove(componentCallbacksC2867o);
        }
        componentCallbacksC2867o.mAdded = false;
        if (N(componentCallbacksC2867o)) {
            this.f30871F = true;
        }
        componentCallbacksC2867o.mRemoving = true;
        k0(componentCallbacksC2867o);
    }

    public final O a(ComponentCallbacksC2867o componentCallbacksC2867o) {
        String str = componentCallbacksC2867o.mPreviousWho;
        if (str != null) {
            W2.b.c(componentCallbacksC2867o, str);
        }
        if (M(2)) {
            componentCallbacksC2867o.toString();
        }
        O oG = g(componentCallbacksC2867o);
        componentCallbacksC2867o.mFragmentManager = this;
        Q q2 = this.f30883c;
        q2.g(oG);
        if (!componentCallbacksC2867o.mDetached) {
            q2.a(componentCallbacksC2867o);
            componentCallbacksC2867o.mRemoving = false;
            if (componentCallbacksC2867o.mView == null) {
                componentCallbacksC2867o.mHiddenChanged = false;
            }
            if (N(componentCallbacksC2867o)) {
                this.f30871F = true;
            }
        }
        return oG;
    }

    public final void a0(ArrayList<C2853a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f30993p) {
                if (i11 != i10) {
                    A(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f30993p) {
                        i11++;
                    }
                }
                A(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            A(arrayList, arrayList2, i11, size);
        }
    }

    public final void b(p pVar) {
        if (this.f30892m == null) {
            this.f30892m = new ArrayList<>();
        }
        this.f30892m.add(pVar);
    }

    public final void b0(Bundle bundle) {
        A a10;
        O o10;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f30901v.f31160b.getClassLoader());
                this.f30891k.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f30901v.f31160b.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        Q q2 = this.f30883c;
        HashMap<String, Bundle> map2 = q2.f30977c;
        map2.clear();
        map2.putAll(map);
        I i10 = (I) bundle.getParcelable("state");
        if (i10 == null) {
            return;
        }
        HashMap<String, O> map3 = q2.f30976b;
        map3.clear();
        Iterator<String> it = i10.f30930a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            a10 = this.f30893n;
            if (!zHasNext) {
                break;
            }
            Bundle bundleI = q2.i(it.next(), null);
            if (bundleI != null) {
                ComponentCallbacksC2867o componentCallbacksC2867o = this.f30879N.f30939a.get(((N) bundleI.getParcelable("state")).f30951b);
                if (componentCallbacksC2867o != null) {
                    if (M(2)) {
                        componentCallbacksC2867o.toString();
                    }
                    o10 = new O(a10, q2, componentCallbacksC2867o, bundleI);
                } else {
                    o10 = new O(this.f30893n, this.f30883c, this.f30901v.f31160b.getClassLoader(), K(), bundleI);
                }
                ComponentCallbacksC2867o componentCallbacksC2867o2 = o10.f30964c;
                componentCallbacksC2867o2.mSavedFragmentState = bundleI;
                componentCallbacksC2867o2.mFragmentManager = this;
                if (M(2)) {
                    componentCallbacksC2867o2.toString();
                }
                o10.j(this.f30901v.f31160b.getClassLoader());
                q2.g(o10);
                o10.f30966e = this.f30900u;
            }
        }
        J j10 = this.f30879N;
        j10.getClass();
        for (ComponentCallbacksC2867o componentCallbacksC2867o3 : new ArrayList(j10.f30939a.values())) {
            if (map3.get(componentCallbacksC2867o3.mWho) == null) {
                if (M(2)) {
                    componentCallbacksC2867o3.toString();
                    Objects.toString(i10.f30930a);
                }
                this.f30879N.c(componentCallbacksC2867o3);
                componentCallbacksC2867o3.mFragmentManager = this;
                O o11 = new O(a10, q2, componentCallbacksC2867o3);
                o11.f30966e = 1;
                o11.i();
                componentCallbacksC2867o3.mRemoving = true;
                o11.i();
            }
        }
        ArrayList<String> arrayList = i10.f30931b;
        q2.f30975a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                ComponentCallbacksC2867o componentCallbacksC2867oB = q2.b(str3);
                if (componentCallbacksC2867oB == null) {
                    throw new IllegalStateException(F9.j.c("No instantiated fragment for (", str3, ")"));
                }
                if (M(2)) {
                    componentCallbacksC2867oB.toString();
                }
                q2.a(componentCallbacksC2867oB);
            }
        }
        if (i10.f30932c != null) {
            this.f30884d = new ArrayList<>(i10.f30932c.length);
            int i11 = 0;
            while (true) {
                C2854b[] c2854bArr = i10.f30932c;
                if (i11 >= c2854bArr.length) {
                    break;
                }
                C2854b c2854b = c2854bArr[i11];
                c2854b.getClass();
                C2853a c2853a = new C2853a(this);
                c2854b.a(c2853a);
                c2853a.f31029t = c2854b.f31038g;
                int i12 = 0;
                while (true) {
                    ArrayList<String> arrayList2 = c2854b.f31033b;
                    if (i12 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = arrayList2.get(i12);
                    if (str4 != null) {
                        c2853a.f30979a.get(i12).f30996b = q2.b(str4);
                    }
                    i12++;
                }
                c2853a.g(1);
                if (M(2)) {
                    c2853a.toString();
                    PrintWriter printWriter = new PrintWriter(new b0());
                    c2853a.k("  ", printWriter, false);
                    printWriter.close();
                }
                this.f30884d.add(c2853a);
                i11++;
            }
        } else {
            this.f30884d = null;
        }
        this.f30889i.set(i10.f30933d);
        String str5 = i10.f30934e;
        if (str5 != null) {
            ComponentCallbacksC2867o componentCallbacksC2867oB2 = q2.b(str5);
            this.f30903y = componentCallbacksC2867oB2;
            r(componentCallbacksC2867oB2);
        }
        ArrayList<String> arrayList3 = i10.f30935f;
        if (arrayList3 != null) {
            for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                this.f30890j.put(arrayList3.get(i13), i10.f30936g.get(i13));
            }
        }
        this.f30870E = new ArrayDeque<>(i10.f30937h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    public final void c(AbstractC2876y<?> abstractC2876y, AbstractC2873v abstractC2873v, ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (this.f30901v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f30901v = abstractC2876y;
        this.w = abstractC2873v;
        this.f30902x = componentCallbacksC2867o;
        CopyOnWriteArrayList<K> copyOnWriteArrayList = this.f30894o;
        if (componentCallbacksC2867o != null) {
            copyOnWriteArrayList.add(new h(componentCallbacksC2867o));
        } else if (abstractC2876y instanceof K) {
            copyOnWriteArrayList.add((K) abstractC2876y);
        }
        if (this.f30902x != null) {
            m0();
        }
        if (abstractC2876y instanceof p089e.C) {
            p089e.C c10 = (p089e.C) abstractC2876y;
            p089e.y yVarM0 = c10.m0();
            this.f30887g = yVarM0;
            androidx.lifecycle.C c11 = c10;
            if (componentCallbacksC2867o != null) {
                c11 = componentCallbacksC2867o;
            }
            yVarM0.a(c11, this.f30888h);
        }
        if (componentCallbacksC2867o != null) {
            J j10 = componentCallbacksC2867o.mFragmentManager.f30879N;
            HashMap<String, J> map = j10.f30940b;
            J j11 = map.get(componentCallbacksC2867o.mWho);
            if (j11 == null) {
                j11 = new J(j10.f30942d);
                map.put(componentCallbacksC2867o.mWho, j11);
            }
            this.f30879N = j11;
        } else if (abstractC2876y instanceof g0) {
            androidx.lifecycle.f0 store = ((g0) abstractC2876y).getViewModelStore();
            J.a aVar = J.f30938g;
            kotlin.jvm.internal.l.g(store, "store");
            p374s3.a.C0822a defaultCreationExtras = p374s3.a.C0822a.f75177b;
            kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
            p413u3.d dVar = new p413u3.d(store, aVar, defaultCreationExtras);
            p445vi.d dVarK = p287ni.a.k(J.class);
            String strH = dVarK.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f30879N = (J) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        } else {
            this.f30879N = new J(false);
        }
        this.f30879N.f30944f = Q();
        this.f30883c.f30978d = this.f30879N;
        Object obj = this.f30901v;
        if ((obj instanceof p218k5.e) && componentCallbacksC2867o == null) {
            p218k5.c savedStateRegistry = ((p218k5.e) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new k5.c.b() { // from class: androidx.fragment.app.F
                @Override // k5.c.b
                public final Bundle a() {
                    return this.f30861a.c0();
                }
            });
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                b0(bundleA);
            }
        }
        Object obj2 = this.f30901v;
        if (obj2 instanceof p152h.i) {
            p152h.e eVarE = ((p152h.i) obj2).e();
            String strE = A.b.e("FragmentManager:", componentCallbacksC2867o != null ? J3.B.a(new StringBuilder(), componentCallbacksC2867o.mWho, ":") : "");
            this.f30867B = eVarE.d(A.c.d(strE, "StartActivityForResult"), new p171i.f(), new i());
            this.f30868C = eVarE.d(A.c.d(strE, "StartIntentSenderForResult"), new l(), new j());
            this.f30869D = eVarE.d(A.c.d(strE, "RequestPermissions"), new p171i.d(), new a());
        }
        Object obj3 = this.f30901v;
        if (obj3 instanceof p235l2.b) {
            ((p235l2.b) obj3).F(this.f30895p);
        }
        Object obj4 = this.f30901v;
        if (obj4 instanceof p235l2.c) {
            ((p235l2.c) obj4).y(this.f30896q);
        }
        Object obj5 = this.f30901v;
        if (obj5 instanceof p215k2.r) {
            ((p215k2.r) obj5).s(this.f30897r);
        }
        Object obj6 = this.f30901v;
        if (obj6 instanceof p215k2.s) {
            ((p215k2.s) obj6).D(this.f30898s);
        }
        Object obj7 = this.f30901v;
        if ((obj7 instanceof InterfaceC6764h) && componentCallbacksC2867o == null) {
            ((InterfaceC6764h) obj7).z(this.f30899t);
        }
    }

    public final Bundle c0() {
        C2854b[] c2854bArr;
        ArrayList<String> arrayList;
        int size;
        Bundle bundle = new Bundle();
        G();
        Iterator it = f().iterator();
        while (it.hasNext()) {
            ((d0) it.next()).e();
        }
        y(true);
        this.f30872G = true;
        this.f30879N.f30944f = true;
        Q q2 = this.f30883c;
        q2.getClass();
        HashMap<String, O> map = q2.f30976b;
        ArrayList<String> arrayList2 = new ArrayList<>(map.size());
        for (O o10 : map.values()) {
            if (o10 != null) {
                ComponentCallbacksC2867o componentCallbacksC2867o = o10.f30964c;
                q2.i(componentCallbacksC2867o.mWho, o10.l());
                arrayList2.add(componentCallbacksC2867o.mWho);
                if (M(2)) {
                    componentCallbacksC2867o.toString();
                    Objects.toString(componentCallbacksC2867o.mSavedFragmentState);
                }
            }
        }
        HashMap<String, Bundle> map2 = this.f30883c.f30977c;
        if (map2.isEmpty()) {
            M(2);
            return bundle;
        }
        Q q10 = this.f30883c;
        synchronized (q10.f30975a) {
            try {
                c2854bArr = null;
                if (q10.f30975a.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList<>(q10.f30975a.size());
                    for (ComponentCallbacksC2867o componentCallbacksC2867o2 : q10.f30975a) {
                        arrayList.add(componentCallbacksC2867o2.mWho);
                        if (M(2)) {
                            componentCallbacksC2867o2.toString();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList<C2853a> arrayList3 = this.f30884d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            c2854bArr = new C2854b[size];
            for (int i10 = 0; i10 < size; i10++) {
                c2854bArr[i10] = new C2854b(this.f30884d.get(i10));
                if (M(2)) {
                    Objects.toString(this.f30884d.get(i10));
                }
            }
        }
        I i11 = new I();
        i11.f30930a = arrayList2;
        i11.f30931b = arrayList;
        i11.f30932c = c2854bArr;
        i11.f30933d = this.f30889i.get();
        ComponentCallbacksC2867o componentCallbacksC2867o3 = this.f30903y;
        if (componentCallbacksC2867o3 != null) {
            i11.f30934e = componentCallbacksC2867o3.mWho;
        }
        i11.f30935f.addAll(this.f30890j.keySet());
        i11.f30936g.addAll(this.f30890j.values());
        i11.f30937h = new ArrayList<>(this.f30870E);
        bundle.putParcelable("state", i11);
        for (String str : this.f30891k.keySet()) {
            bundle.putBundle(A.b.e("result_", str), this.f30891k.get(str));
        }
        for (String str2 : map2.keySet()) {
            bundle.putBundle(A.b.e("fragment_", str2), map2.get(str2));
        }
        return bundle;
    }

    public final void d(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (M(2)) {
            Objects.toString(componentCallbacksC2867o);
        }
        if (componentCallbacksC2867o.mDetached) {
            componentCallbacksC2867o.mDetached = false;
            if (componentCallbacksC2867o.mAdded) {
                return;
            }
            this.f30883c.a(componentCallbacksC2867o);
            if (M(2)) {
                componentCallbacksC2867o.toString();
            }
            if (N(componentCallbacksC2867o)) {
                this.f30871F = true;
            }
        }
    }

    public final ComponentCallbacksC2867o.n d0(ComponentCallbacksC2867o componentCallbacksC2867o) {
        O o10 = this.f30883c.f30976b.get(componentCallbacksC2867o.mWho);
        if (o10 == null || !o10.f30964c.equals(componentCallbacksC2867o)) {
            l0(new IllegalStateException(A.b.d("Fragment ", componentCallbacksC2867o, " is not currently in the FragmentManager")));
            throw null;
        }
        if (o10.f30964c.mState > -1) {
            return new ComponentCallbacksC2867o.n(o10.l());
        }
        return null;
    }

    public final void e() {
        this.f30882b = false;
        this.f30877L.clear();
        this.f30876K.clear();
    }

    public final void e0() {
        synchronized (this.f30881a) {
            try {
                if (this.f30881a.size() == 1) {
                    this.f30901v.f31161c.removeCallbacks(this.f30880O);
                    this.f30901v.f31161c.post(this.f30880O);
                    m0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final HashSet f() {
        Object c2861i;
        HashSet hashSet = new HashSet();
        Iterator it = this.f30883c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((O) it.next()).f30964c.mContainer;
            if (viewGroup != null) {
                e0 factory = L();
                kotlin.jvm.internal.l.g(factory, "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof d0) {
                    c2861i = (d0) tag;
                } else {
                    c2861i = new C2861i(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c2861i);
                }
                hashSet.add(c2861i);
            }
        }
        return hashSet;
    }

    public final void f0(ComponentCallbacksC2867o componentCallbacksC2867o, boolean z10) {
        ViewGroup viewGroupJ = J(componentCallbacksC2867o);
        if (viewGroupJ == null || !(viewGroupJ instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupJ).setDrawDisappearingViewsLast(!z10);
    }

    public final O g(ComponentCallbacksC2867o componentCallbacksC2867o) {
        String str = componentCallbacksC2867o.mWho;
        Q q2 = this.f30883c;
        O o10 = q2.f30976b.get(str);
        if (o10 != null) {
            return o10;
        }
        O o11 = new O(this.f30893n, q2, componentCallbacksC2867o);
        o11.j(this.f30901v.f31160b.getClassLoader());
        o11.f30966e = this.f30900u;
        return o11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final void g0(String str, Bundle bundle) {
        o oVar = this.l.get(str);
        if (oVar != null) {
            if (oVar.f30919a.b().a(AbstractC2922u.b.STARTED)) {
                oVar.b(str, bundle);
            } else {
                this.f30891k.put(str, bundle);
            }
        } else {
            this.f30891k.put(str, bundle);
        }
        if (M(2)) {
            Objects.toString(bundle);
        }
    }

    public final void h(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (M(2)) {
            Objects.toString(componentCallbacksC2867o);
        }
        if (componentCallbacksC2867o.mDetached) {
            return;
        }
        componentCallbacksC2867o.mDetached = true;
        if (componentCallbacksC2867o.mAdded) {
            if (M(2)) {
                componentCallbacksC2867o.toString();
            }
            Q q2 = this.f30883c;
            synchronized (q2.f30975a) {
                q2.f30975a.remove(componentCallbacksC2867o);
            }
            componentCallbacksC2867o.mAdded = false;
            if (N(componentCallbacksC2867o)) {
                this.f30871F = true;
            }
            k0(componentCallbacksC2867o);
        }
    }

    @SuppressLint({"SyntheticAccessor"})
    public final void h0(String str, androidx.lifecycle.C c10, M m10) {
        AbstractC2922u lifecycle = c10.getLifecycle();
        if (lifecycle.b() == AbstractC2922u.b.DESTROYED) {
            return;
        }
        g gVar = new g(str, m10, lifecycle);
        o oVarPut = this.l.put(str, new o(lifecycle, m10, gVar));
        if (oVarPut != null) {
            oVarPut.f30919a.d(oVarPut.f30921c);
        }
        if (M(2)) {
            lifecycle.toString();
            Objects.toString(m10);
        }
        lifecycle.a(gVar);
    }

    public final void i(boolean z10, Configuration configuration) {
        if (z10 && (this.f30901v instanceof p235l2.b)) {
            l0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null) {
                componentCallbacksC2867o.performConfigurationChanged(configuration);
                if (z10) {
                    componentCallbacksC2867o.mChildFragmentManager.i(true, configuration);
                }
            }
        }
    }

    public final void i0(ComponentCallbacksC2867o componentCallbacksC2867o, AbstractC2922u.b bVar) {
        if (componentCallbacksC2867o.equals(this.f30883c.b(componentCallbacksC2867o.mWho)) && (componentCallbacksC2867o.mHost == null || componentCallbacksC2867o.mFragmentManager == this)) {
            componentCallbacksC2867o.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + componentCallbacksC2867o + " is not an active fragment of FragmentManager " + this);
    }

    public final boolean j(MenuItem menuItem) {
        if (this.f30900u < 1) {
            return false;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null && componentCallbacksC2867o.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void j0(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (componentCallbacksC2867o != null) {
            if (!componentCallbacksC2867o.equals(this.f30883c.b(componentCallbacksC2867o.mWho)) || (componentCallbacksC2867o.mHost != null && componentCallbacksC2867o.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + componentCallbacksC2867o + " is not an active fragment of FragmentManager " + this);
            }
        }
        ComponentCallbacksC2867o componentCallbacksC2867o2 = this.f30903y;
        this.f30903y = componentCallbacksC2867o;
        r(componentCallbacksC2867o2);
        r(this.f30903y);
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        if (this.f30900u < 1) {
            return false;
        }
        ArrayList<ComponentCallbacksC2867o> arrayList = null;
        boolean z10 = false;
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null && componentCallbacksC2867o.isMenuVisible() && componentCallbacksC2867o.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(componentCallbacksC2867o);
                z10 = true;
            }
        }
        if (this.f30885e != null) {
            for (int i10 = 0; i10 < this.f30885e.size(); i10++) {
                ComponentCallbacksC2867o componentCallbacksC2867o2 = this.f30885e.get(i10);
                if (arrayList == null || !arrayList.contains(componentCallbacksC2867o2)) {
                    componentCallbacksC2867o2.onDestroyOptionsMenu();
                }
            }
        }
        this.f30885e = arrayList;
        return z10;
    }

    public final void k0(ComponentCallbacksC2867o componentCallbacksC2867o) {
        ViewGroup viewGroupJ = J(componentCallbacksC2867o);
        if (viewGroupJ != null) {
            if (componentCallbacksC2867o.getPopExitAnim() + componentCallbacksC2867o.getPopEnterAnim() + componentCallbacksC2867o.getExitAnim() + componentCallbacksC2867o.getEnterAnim() > 0) {
                if (viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupJ.setTag(R.id.visible_removing_fragment_view_tag, componentCallbacksC2867o);
                }
                ((ComponentCallbacksC2867o) viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(componentCallbacksC2867o.getPopDirection());
            }
        }
    }

    public final void l() {
        boolean zIsChangingConfigurations = true;
        this.f30874I = true;
        y(true);
        Iterator it = f().iterator();
        while (it.hasNext()) {
            ((d0) it.next()).e();
        }
        AbstractC2876y<?> abstractC2876y = this.f30901v;
        boolean z10 = abstractC2876y instanceof g0;
        Q q2 = this.f30883c;
        if (z10) {
            zIsChangingConfigurations = q2.f30978d.f30943e;
        } else {
            ActivityC2871t activityC2871t = abstractC2876y.f31160b;
            if (activityC2871t != null) {
                zIsChangingConfigurations = true ^ activityC2871t.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator<C2855c> it2 = this.f30890j.values().iterator();
            while (it2.hasNext()) {
                for (String str : it2.next().f31045a) {
                    J j10 = q2.f30978d;
                    j10.getClass();
                    M(3);
                    j10.b(str, false);
                }
            }
        }
        u(-1);
        Object obj = this.f30901v;
        if (obj instanceof p235l2.c) {
            ((p235l2.c) obj).h(this.f30896q);
        }
        Object obj2 = this.f30901v;
        if (obj2 instanceof p235l2.b) {
            ((p235l2.b) obj2).a(this.f30895p);
        }
        Object obj3 = this.f30901v;
        if (obj3 instanceof p215k2.r) {
            ((p215k2.r) obj3).q(this.f30897r);
        }
        Object obj4 = this.f30901v;
        if (obj4 instanceof p215k2.s) {
            ((p215k2.s) obj4).d(this.f30898s);
        }
        Object obj5 = this.f30901v;
        if ((obj5 instanceof InterfaceC6764h) && this.f30902x == null) {
            ((InterfaceC6764h) obj5).n(this.f30899t);
        }
        this.f30901v = null;
        this.w = null;
        this.f30902x = null;
        if (this.f30887g != null) {
            this.f30888h.e();
            this.f30887g = null;
        }
        p152h.h hVar = this.f30867B;
        if (hVar != null) {
            hVar.b();
            this.f30868C.b();
            this.f30869D.b();
        }
    }

    public final void l0(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new b0());
        AbstractC2876y<?> abstractC2876y = this.f30901v;
        try {
            if (abstractC2876y != null) {
                abstractC2876y.g(printWriter, new String[0]);
            } else {
                v("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    public final void m(boolean z10) {
        if (z10 && (this.f30901v instanceof p235l2.c)) {
            l0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null) {
                componentCallbacksC2867o.performLowMemory();
                if (z10) {
                    componentCallbacksC2867o.mChildFragmentManager.m(true);
                }
            }
        }
    }

    public final void m0() {
        synchronized (this.f30881a) {
            try {
                if (this.f30881a.isEmpty()) {
                    this.f30888h.f(H() > 0 && P(this.f30902x));
                } else {
                    this.f30888h.f(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void n(boolean z10, boolean z11) {
        if (z11 && (this.f30901v instanceof p215k2.r)) {
            l0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null) {
                componentCallbacksC2867o.performMultiWindowModeChanged(z10);
                if (z11) {
                    componentCallbacksC2867o.mChildFragmentManager.n(z10, true);
                }
            }
        }
    }

    public final void o() {
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.e()) {
            if (componentCallbacksC2867o != null) {
                componentCallbacksC2867o.onHiddenChanged(componentCallbacksC2867o.isHidden());
                componentCallbacksC2867o.mChildFragmentManager.o();
            }
        }
    }

    public final boolean p(MenuItem menuItem) {
        if (this.f30900u < 1) {
            return false;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null && componentCallbacksC2867o.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void q(Menu menu) {
        if (this.f30900u < 1) {
            return;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null) {
                componentCallbacksC2867o.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void r(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (componentCallbacksC2867o != null) {
            if (componentCallbacksC2867o.equals(this.f30883c.b(componentCallbacksC2867o.mWho))) {
                componentCallbacksC2867o.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void s(boolean z10, boolean z11) {
        if (z11 && (this.f30901v instanceof p215k2.s)) {
            l0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null) {
                componentCallbacksC2867o.performPictureInPictureModeChanged(z10);
                if (z11) {
                    componentCallbacksC2867o.mChildFragmentManager.s(z10, true);
                }
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean z10 = false;
        if (this.f30900u < 1) {
            return false;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o : this.f30883c.f()) {
            if (componentCallbacksC2867o != null && componentCallbacksC2867o.isMenuVisible() && componentCallbacksC2867o.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30902x;
        if (componentCallbacksC2867o != null) {
            sb2.append(componentCallbacksC2867o.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f30902x)));
            sb2.append("}");
        } else {
            AbstractC2876y<?> abstractC2876y = this.f30901v;
            if (abstractC2876y != null) {
                sb2.append(abstractC2876y.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f30901v)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public final void u(int i10) {
        try {
            this.f30882b = true;
            for (O o10 : this.f30883c.f30976b.values()) {
                if (o10 != null) {
                    o10.f30966e = i10;
                }
            }
            R(i10, false);
            Iterator it = f().iterator();
            while (it.hasNext()) {
                ((d0) it.next()).e();
            }
            this.f30882b = false;
            y(true);
        } catch (Throwable th2) {
            this.f30882b = false;
            throw th2;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strD = A.c.d(str, "    ");
        Q q2 = this.f30883c;
        q2.getClass();
        String str2 = str + "    ";
        HashMap<String, O> map = q2.f30976b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (O o10 : map.values()) {
                printWriter.print(str);
                if (o10 != null) {
                    ComponentCallbacksC2867o componentCallbacksC2867o = o10.f30964c;
                    printWriter.println(componentCallbacksC2867o);
                    componentCallbacksC2867o.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList<ComponentCallbacksC2867o> arrayList = q2.f30975a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size3; i10++) {
                ComponentCallbacksC2867o componentCallbacksC2867o2 = arrayList.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC2867o2.toString());
            }
        }
        ArrayList<ComponentCallbacksC2867o> arrayList2 = this.f30885e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i11 = 0; i11 < size2; i11++) {
                ComponentCallbacksC2867o componentCallbacksC2867o3 = this.f30885e.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC2867o3.toString());
            }
        }
        ArrayList<C2853a> arrayList3 = this.f30884d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i12 = 0; i12 < size; i12++) {
                C2853a c2853a = this.f30884d.get(i12);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i12);
                printWriter.print(": ");
                printWriter.println(c2853a.toString());
                c2853a.k(strD, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f30889i.get());
        synchronized (this.f30881a) {
            try {
                int size4 = this.f30881a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i13 = 0; i13 < size4; i13++) {
                        Object obj = (q) this.f30881a.get(i13);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i13);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f30901v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.w);
        if (this.f30902x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f30902x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f30900u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f30872G);
        printWriter.print(" mStopped=");
        printWriter.print(this.f30873H);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f30874I);
        if (this.f30871F) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f30871F);
        }
    }

    public final void w(q qVar, boolean z10) {
        if (!z10) {
            if (this.f30901v == null) {
                if (!this.f30874I) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (Q()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f30881a) {
            try {
                if (this.f30901v == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f30881a.add(qVar);
                    e0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void x(boolean z10) {
        if (this.f30882b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f30901v == null) {
            if (!this.f30874I) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f30901v.f31161c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10 && Q()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f30876K == null) {
            this.f30876K = new ArrayList<>();
            this.f30877L = new ArrayList<>();
        }
    }

    public final boolean y(boolean z10) {
        boolean zA;
        x(z10);
        boolean z11 = false;
        while (true) {
            ArrayList<C2853a> arrayList = this.f30876K;
            ArrayList<Boolean> arrayList2 = this.f30877L;
            synchronized (this.f30881a) {
                if (this.f30881a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.f30881a.size();
                        zA = false;
                        for (int i10 = 0; i10 < size; i10++) {
                            zA |= this.f30881a.get(i10).a(arrayList, arrayList2);
                        }
                        this.f30881a.clear();
                        this.f30901v.f31161c.removeCallbacks(this.f30880O);
                    } catch (Throwable th2) {
                        this.f30881a.clear();
                        this.f30901v.f31161c.removeCallbacks(this.f30880O);
                        throw th2;
                    }
                }
            }
            if (!zA) {
                break;
            }
            this.f30882b = true;
            try {
                a0(this.f30876K, this.f30877L);
                e();
                z11 = true;
            } catch (Throwable th3) {
                e();
                throw th3;
            }
        }
        m0();
        if (this.f30875J) {
            this.f30875J = false;
            for (O o10 : this.f30883c.d()) {
                ComponentCallbacksC2867o componentCallbacksC2867o = o10.f30964c;
                if (componentCallbacksC2867o.mDeferStart) {
                    if (this.f30882b) {
                        this.f30875J = true;
                    } else {
                        componentCallbacksC2867o.mDeferStart = false;
                        o10.i();
                    }
                }
            }
        }
        this.f30883c.f30976b.values().removeAll(Collections.singleton(null));
        return z11;
    }

    public final void z(C2853a c2853a, boolean z10) {
        if (z10 && (this.f30901v == null || this.f30874I)) {
            return;
        }
        x(z10);
        c2853a.a(this.f30876K, this.f30877L);
        this.f30882b = true;
        try {
            a0(this.f30876K, this.f30877L);
            e();
            m0();
            boolean z11 = this.f30875J;
            Q q2 = this.f30883c;
            if (z11) {
                this.f30875J = false;
                for (O o10 : q2.d()) {
                    ComponentCallbacksC2867o componentCallbacksC2867o = o10.f30964c;
                    if (componentCallbacksC2867o.mDeferStart) {
                        if (this.f30882b) {
                            this.f30875J = true;
                        } else {
                            componentCallbacksC2867o.mDeferStart = false;
                            o10.i();
                        }
                    }
                }
            }
            q2.f30976b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th2) {
            e();
            throw th2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class m {
        @Deprecated
        public void a(ComponentCallbacksC2867o componentCallbacksC2867o) {
        }

        public void b(ComponentCallbacksC2867o componentCallbacksC2867o) {
        }

        public void c(ComponentCallbacksC2867o componentCallbacksC2867o) {
        }

        public void e(ComponentCallbacksC2867o componentCallbacksC2867o) {
        }

        public void f(ComponentCallbacksC2867o componentCallbacksC2867o) {
        }

        public void h(ComponentCallbacksC2867o componentCallbacksC2867o) {
        }

        public void d(ComponentCallbacksC2867o componentCallbacksC2867o, Bundle bundle) {
        }

        public void g(G g10, ComponentCallbacksC2867o componentCallbacksC2867o, View view, Bundle bundle) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface p {
        void c();

        default void a(ComponentCallbacksC2867o componentCallbacksC2867o, boolean z10) {
        }

        default void b(ComponentCallbacksC2867o componentCallbacksC2867o, boolean z10) {
        }
    }
}
