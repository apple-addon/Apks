package androidx.fragment.app;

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
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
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
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p000A.C0001b;
import p000A.C0002c;
import p118F9.C1364j;
import p150H.C1787a;
import p174I3.C2212d;
import p195J3.C2446B;
import p196J4.C2802w1;
import p460W2.C7386b;
import p609e.AbstractC18209t;
import p609e.C18214y;
import p609e.InterfaceC18185C;
import p661h.AbstractC18836e;
import p661h.C18832a;
import p661h.C18839h;
import p661h.C18841j;
import p661h.InterfaceC18833b;
import p661h.InterfaceC18840i;
import p681i.AbstractC19021a;
import p681i.C19024d;
import p681i.C19026f;
import p725k2.C19648h;
import p725k2.C19661u;
import p725k2.InterfaceC19658r;
import p725k2.InterfaceC19659s;
import p728k5.C19677c;
import p728k5.InterfaceC19679e;
import p742l2.InterfaceC20118b;
import p742l2.InterfaceC20119c;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p922w2.InterfaceC24286a;
import p943x2.InterfaceC24886h;
import p943x2.InterfaceC24889k;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.fragment.app.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8989G {

    /* JADX INFO: renamed from: B */
    public C18839h f31324B;

    /* JADX INFO: renamed from: C */
    public C18839h f31325C;

    /* JADX INFO: renamed from: D */
    public C18839h f31326D;

    /* JADX INFO: renamed from: F */
    public boolean f31328F;

    /* JADX INFO: renamed from: G */
    public boolean f31329G;

    /* JADX INFO: renamed from: H */
    public boolean f31330H;

    /* JADX INFO: renamed from: I */
    public boolean f31331I;

    /* JADX INFO: renamed from: J */
    public boolean f31332J;

    /* JADX INFO: renamed from: K */
    public ArrayList<C9008a> f31333K;

    /* JADX INFO: renamed from: L */
    public ArrayList<Boolean> f31334L;

    /* JADX INFO: renamed from: M */
    public ArrayList<ComponentCallbacksC9028o> f31335M;

    /* JADX INFO: renamed from: N */
    public C8992J f31336N;

    /* JADX INFO: renamed from: b */
    public boolean f31339b;

    /* JADX INFO: renamed from: d */
    public ArrayList<C9008a> f31341d;

    /* JADX INFO: renamed from: e */
    public ArrayList<ComponentCallbacksC9028o> f31342e;

    /* JADX INFO: renamed from: g */
    public C18214y f31344g;

    /* JADX INFO: renamed from: m */
    public ArrayList<p> f31350m;

    /* JADX INFO: renamed from: v */
    public AbstractC9038y<?> f31359v;

    /* JADX INFO: renamed from: w */
    public AbstractC9035v f31360w;

    /* JADX INFO: renamed from: x */
    public ComponentCallbacksC9028o f31361x;

    /* JADX INFO: renamed from: y */
    public ComponentCallbacksC9028o f31362y;

    /* JADX INFO: renamed from: a */
    public final ArrayList<q> f31338a = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final C8999Q f31340c = new C8999Q();

    /* JADX INFO: renamed from: f */
    public final LayoutInflaterFactory2C9039z f31343f = new LayoutInflaterFactory2C9039z(this);

    /* JADX INFO: renamed from: h */
    public final b f31345h = new b();

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f31346i = new AtomicInteger();

    /* JADX INFO: renamed from: j */
    public final Map<String, C9012c> f31347j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k */
    public final Map<String, Bundle> f31348k = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: l */
    public final Map<String, o> f31349l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n */
    public final C8978A f31351n = new C8978A(this);

    /* JADX INFO: renamed from: o */
    public final CopyOnWriteArrayList<InterfaceC8993K> f31352o = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: p */
    public final C8979B f31353p = new InterfaceC24286a() { // from class: androidx.fragment.app.B
        @Override // p922w2.InterfaceC24286a
        public final void accept(Object obj) {
            Configuration configuration = (Configuration) obj;
            AbstractC8989G abstractC8989G = this.f31309a;
            if (abstractC8989G.m12165O()) {
                abstractC8989G.m12192i(false, configuration);
            }
        }
    };

    /* JADX INFO: renamed from: q */
    public final C8980C f31354q = new InterfaceC24286a() { // from class: androidx.fragment.app.C
        @Override // p922w2.InterfaceC24286a
        public final void accept(Object obj) {
            Integer num = (Integer) obj;
            AbstractC8989G abstractC8989G = this.f31310a;
            if (abstractC8989G.m12165O() && num.intValue() == 80) {
                abstractC8989G.m12200m(false);
            }
        }
    };

    /* JADX INFO: renamed from: r */
    public final C8981D f31355r = new InterfaceC24286a() { // from class: androidx.fragment.app.D
        @Override // p922w2.InterfaceC24286a
        public final void accept(Object obj) {
            C19648h c19648h = (C19648h) obj;
            AbstractC8989G abstractC8989G = this.f31311a;
            if (abstractC8989G.m12165O()) {
                abstractC8989G.m12202n(c19648h.f63367a, false);
            }
        }
    };

    /* JADX INFO: renamed from: s */
    public final C8987E f31356s = new InterfaceC24286a() { // from class: androidx.fragment.app.E
        @Override // p922w2.InterfaceC24286a
        public final void accept(Object obj) {
            C19661u c19661u = (C19661u) obj;
            AbstractC8989G abstractC8989G = this.f31317a;
            if (abstractC8989G.m12165O()) {
                abstractC8989G.m12207s(c19661u.f63440a, false);
            }
        }
    };

    /* JADX INFO: renamed from: t */
    public final c f31357t = new c();

    /* JADX INFO: renamed from: u */
    public int f31358u = -1;

    /* JADX INFO: renamed from: z */
    public final d f31363z = new d();

    /* JADX INFO: renamed from: A */
    public final e f31323A = new e();

    /* JADX INFO: renamed from: E */
    public ArrayDeque<n> f31327E = new ArrayDeque<>();

    /* JADX INFO: renamed from: O */
    public final f f31337O = new f();

    /* JADX INFO: renamed from: androidx.fragment.app.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC18833b<Map<String, Boolean>> {
        public a() {
        }

        @Override // p661h.InterfaceC18833b
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: c */
        public final void mo1509c(Map<String, Boolean> map) {
            Map<String, Boolean> map2 = map;
            String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            AbstractC8989G abstractC8989G = AbstractC8989G.this;
            n nVarPollFirst = abstractC8989G.f31327E.pollFirst();
            if (nVarPollFirst == null) {
                return;
            }
            ComponentCallbacksC9028o componentCallbacksC9028oM12259c = abstractC8989G.f31340c.m12259c(nVarPollFirst.f31376a);
            if (componentCallbacksC9028oM12259c == null) {
                return;
            }
            componentCallbacksC9028oM12259c.onRequestPermissionsResult(nVarPollFirst.f31377b, strArr, iArr);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AbstractC18209t {
        public b() {
            super(false);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            AbstractC8989G abstractC8989G = AbstractC8989G.this;
            abstractC8989G.m12213y(true);
            if (abstractC8989G.f31345h.f58552a) {
                abstractC8989G.m12170U();
            } else {
                abstractC8989G.f31344g.m24234d();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements InterfaceC24889k {
        public c() {
        }

        @Override // p943x2.InterfaceC24889k
        /* JADX INFO: renamed from: a */
        public final void mo12215a(Menu menu) {
            AbstractC8989G.this.m12205q(menu);
        }

        @Override // p943x2.InterfaceC24889k
        /* JADX INFO: renamed from: b */
        public final void mo12216b(Menu menu) {
            AbstractC8989G.this.m12208t(menu);
        }

        @Override // p943x2.InterfaceC24889k
        /* JADX INFO: renamed from: c */
        public final boolean mo12217c(MenuItem menuItem) {
            return AbstractC8989G.this.m12204p(menuItem);
        }

        @Override // p943x2.InterfaceC24889k
        /* JADX INFO: renamed from: d */
        public final void mo12218d(Menu menu, MenuInflater menuInflater) {
            AbstractC8989G.this.m12196k(menu, menuInflater);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends C9037x {
        public d() {
        }

        @Override // androidx.fragment.app.C9037x
        /* JADX INFO: renamed from: a */
        public final ComponentCallbacksC9028o mo12219a(String str) {
            return ComponentCallbacksC9028o.instantiate(AbstractC8989G.this.f31359v.f31623b, str, null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements InterfaceC9017e0 {
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC8989G.this.m12213y(true);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g implements InterfaceC9129A {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f31369a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC8995M f31370b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC9187u f31371c;

        public g(String str, InterfaceC8995M interfaceC8995M, AbstractC9187u abstractC9187u) {
            this.f31369a = str;
            this.f31370b = interfaceC8995M;
            this.f31371c = abstractC9187u;
        }

        @Override // androidx.lifecycle.InterfaceC9129A
        /* JADX INFO: renamed from: i */
        public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
            Bundle bundle;
            AbstractC9187u.a aVar2 = AbstractC9187u.a.ON_START;
            AbstractC8989G abstractC8989G = AbstractC8989G.this;
            String str = this.f31369a;
            if (aVar == aVar2 && (bundle = abstractC8989G.f31348k.get(str)) != null) {
                this.f31370b.mo831b(str, bundle);
                abstractC8989G.f31348k.remove(str);
                AbstractC8989G.m12151M(2);
            }
            if (aVar == AbstractC9187u.a.ON_DESTROY) {
                this.f31371c.mo12772d(this);
                abstractC8989G.f31349l.remove(str);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h implements InterfaceC8993K {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC9028o f31373a;

        public h(ComponentCallbacksC9028o componentCallbacksC9028o) {
            this.f31373a = componentCallbacksC9028o;
        }

        @Override // androidx.fragment.app.InterfaceC8993K
        /* JADX INFO: renamed from: b */
        public final void mo5670b(AbstractC8989G abstractC8989G, ComponentCallbacksC9028o componentCallbacksC9028o) {
            this.f31373a.onAttachFragment(componentCallbacksC9028o);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i implements InterfaceC18833b<C18832a> {
        public i() {
        }

        @Override // p661h.InterfaceC18833b
        /* JADX INFO: renamed from: c */
        public final void mo1509c(C18832a c18832a) {
            C18832a c18832a2 = c18832a;
            AbstractC8989G abstractC8989G = AbstractC8989G.this;
            n nVarPollLast = abstractC8989G.f31327E.pollLast();
            if (nVarPollLast == null) {
                return;
            }
            ComponentCallbacksC9028o componentCallbacksC9028oM12259c = abstractC8989G.f31340c.m12259c(nVarPollLast.f31376a);
            if (componentCallbacksC9028oM12259c == null) {
                return;
            }
            componentCallbacksC9028oM12259c.onActivityResult(nVarPollLast.f31377b, c18832a2.f60505a, c18832a2.f60506b);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j implements InterfaceC18833b<C18832a> {
        public j() {
        }

        @Override // p661h.InterfaceC18833b
        /* JADX INFO: renamed from: c */
        public final void mo1509c(C18832a c18832a) {
            C18832a c18832a2 = c18832a;
            AbstractC8989G abstractC8989G = AbstractC8989G.this;
            n nVarPollFirst = abstractC8989G.f31327E.pollFirst();
            if (nVarPollFirst == null) {
                return;
            }
            ComponentCallbacksC9028o componentCallbacksC9028oM12259c = abstractC8989G.f31340c.m12259c(nVarPollFirst.f31376a);
            if (componentCallbacksC9028oM12259c == null) {
                return;
            }
            componentCallbacksC9028oM12259c.onActivityResult(nVarPollFirst.f31377b, c18832a2.f60505a, c18832a2.f60506b);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$k */
    /* JADX INFO: compiled from: MusicApp */
    public interface k {
        int getId();

        String getName();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends AbstractC19021a<C18841j, C18832a> {
        @Override // p681i.AbstractC19021a
        /* JADX INFO: renamed from: a */
        public final Intent mo12220a(Context context, C18841j c18841j) {
            Bundle bundleExtra;
            C18841j c18841j2 = c18841j;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = c18841j2.f60530b;
            if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    IntentSender intentSender = c18841j2.f60529a;
                    C19981l.m26525g(intentSender, "intentSender");
                    c18841j2 = new C18841j(intentSender, null, c18841j2.f60531c, c18841j2.f60532d);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c18841j2);
            if (AbstractC8989G.m12151M(2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // p681i.AbstractC19021a
        /* JADX INFO: renamed from: c */
        public final C18832a mo12221c(int i10, Intent intent) {
            return new C18832a(i10, intent);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$n */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class n implements Parcelable {
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public String f31376a;

        /* JADX INFO: renamed from: b */
        public int f31377b;

        /* JADX INFO: renamed from: androidx.fragment.app.G$n$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<n> {
            @Override // android.os.Parcelable.Creator
            public final n createFromParcel(Parcel parcel) {
                n nVar = new n();
                nVar.f31376a = parcel.readString();
                nVar.f31377b = parcel.readInt();
                return nVar;
            }

            @Override // android.os.Parcelable.Creator
            public final n[] newArray(int i10) {
                return new n[i10];
            }
        }

        public n(String str, int i10) {
            this.f31376a = str;
            this.f31377b = i10;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f31376a);
            parcel.writeInt(this.f31377b);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$o */
    /* JADX INFO: compiled from: MusicApp */
    public static class o implements InterfaceC8995M {

        /* JADX INFO: renamed from: a */
        public final AbstractC9187u f31378a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC8995M f31379b;

        /* JADX INFO: renamed from: c */
        public final g f31380c;

        public o(AbstractC9187u abstractC9187u, InterfaceC8995M interfaceC8995M, g gVar) {
            this.f31378a = abstractC9187u;
            this.f31379b = interfaceC8995M;
            this.f31380c = gVar;
        }

        @Override // androidx.fragment.app.InterfaceC8995M
        /* JADX INFO: renamed from: b */
        public final void mo831b(String str, Bundle bundle) {
            this.f31379b.mo831b(str, bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$q */
    /* JADX INFO: compiled from: MusicApp */
    public interface q {
        /* JADX INFO: renamed from: a */
        boolean mo12230a(ArrayList<C9008a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$r */
    /* JADX INFO: compiled from: MusicApp */
    public class r implements q {

        /* JADX INFO: renamed from: a */
        public final String f31381a;

        /* JADX INFO: renamed from: b */
        public final int f31382b;

        /* JADX INFO: renamed from: c */
        public final int f31383c;

        public r(String str, int i10, int i11) {
            this.f31381a = str;
            this.f31382b = i10;
            this.f31383c = i11;
        }

        @Override // androidx.fragment.app.AbstractC8989G.q
        /* JADX INFO: renamed from: a */
        public final boolean mo12230a(ArrayList<C9008a> arrayList, ArrayList<Boolean> arrayList2) {
            ComponentCallbacksC9028o componentCallbacksC9028o = AbstractC8989G.this.f31362y;
            if (componentCallbacksC9028o == null || this.f31382b >= 0 || this.f31381a != null || !componentCallbacksC9028o.getChildFragmentManager().m12171V(-1, 0)) {
                return AbstractC8989G.this.m12172W(arrayList, arrayList2, this.f31381a, this.f31382b, this.f31383c);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$s */
    /* JADX INFO: compiled from: MusicApp */
    public class s implements q {

        /* JADX INFO: renamed from: a */
        public final String f31385a;

        public s(String str) {
            this.f31385a = str;
        }

        @Override // androidx.fragment.app.AbstractC8989G.q
        /* JADX INFO: renamed from: a */
        public final boolean mo12230a(ArrayList<C9008a> arrayList, ArrayList<Boolean> arrayList2) {
            AbstractC8989G abstractC8989G = AbstractC8989G.this;
            C9012c c9012cRemove = abstractC8989G.f31347j.remove(this.f31385a);
            boolean z10 = false;
            if (c9012cRemove == null) {
                return false;
            }
            HashMap map = new HashMap();
            for (C9008a c9008a : arrayList) {
                if (c9008a.f31491u) {
                    Iterator<AbstractC9000S.a> it = c9008a.f31439a.iterator();
                    while (it.hasNext()) {
                        ComponentCallbacksC9028o componentCallbacksC9028o = it.next().f31457b;
                        if (componentCallbacksC9028o != null) {
                            map.put(componentCallbacksC9028o.mWho, componentCallbacksC9028o);
                        }
                    }
                }
            }
            ArrayList<String> arrayList3 = c9012cRemove.f31507a;
            HashMap map2 = new HashMap(arrayList3.size());
            for (String str : arrayList3) {
                ComponentCallbacksC9028o componentCallbacksC9028o2 = (ComponentCallbacksC9028o) map.get(str);
                if (componentCallbacksC9028o2 != null) {
                    map2.put(componentCallbacksC9028o2.mWho, componentCallbacksC9028o2);
                } else {
                    Bundle bundleM12265i = abstractC8989G.f31340c.m12265i(str, null);
                    if (bundleM12265i != null) {
                        ClassLoader classLoader = abstractC8989G.f31359v.f31623b.getClassLoader();
                        ComponentCallbacksC9028o componentCallbacksC9028oM12243a = ((C8996N) bundleM12265i.getParcelable("state")).m12243a(abstractC8989G.m12163K(), classLoader);
                        componentCallbacksC9028oM12243a.mSavedFragmentState = bundleM12265i;
                        if (bundleM12265i.getBundle("savedInstanceState") == null) {
                            componentCallbacksC9028oM12243a.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                        }
                        Bundle bundle = bundleM12265i.getBundle("arguments");
                        if (bundle != null) {
                            bundle.setClassLoader(classLoader);
                        }
                        componentCallbacksC9028oM12243a.setArguments(bundle);
                        map2.put(componentCallbacksC9028oM12243a.mWho, componentCallbacksC9028oM12243a);
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (C9010b c9010b : c9012cRemove.f31508b) {
                c9010b.getClass();
                C9008a c9008a2 = new C9008a(abstractC8989G);
                c9010b.m12307a(c9008a2);
                int i10 = 0;
                while (true) {
                    ArrayList<String> arrayList5 = c9010b.f31494b;
                    if (i10 < arrayList5.size()) {
                        String str2 = arrayList5.get(i10);
                        if (str2 != null) {
                            ComponentCallbacksC9028o componentCallbacksC9028o3 = (ComponentCallbacksC9028o) map2.get(str2);
                            if (componentCallbacksC9028o3 == null) {
                                throw new IllegalStateException(C2212d.m3578e(new StringBuilder("Restoring FragmentTransaction "), c9010b.f31498f, " failed due to missing saved state for Fragment (", str2, ")"));
                            }
                            c9008a2.f31439a.get(i10).f31457b = componentCallbacksC9028o3;
                        }
                        i10++;
                    }
                }
                arrayList4.add(c9008a2);
            }
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                ((C9008a) it2.next()).mo12230a(arrayList, arrayList2);
                z10 = true;
            }
            return z10;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$t */
    /* JADX INFO: compiled from: MusicApp */
    public class t implements q {

        /* JADX INFO: renamed from: a */
        public final String f31387a;

        public t(String str) {
            this.f31387a = str;
        }

        @Override // androidx.fragment.app.AbstractC8989G.q
        /* JADX INFO: renamed from: a */
        public final boolean mo12230a(ArrayList<C9008a> arrayList, ArrayList<Boolean> arrayList2) throws Throwable {
            int i10;
            AbstractC8989G abstractC8989G = AbstractC8989G.this;
            String str = this.f31387a;
            byte b10 = -1;
            int iM12156C = abstractC8989G.m12156C(-1, str, true);
            if (iM12156C < 0) {
                return false;
            }
            int i11 = iM12156C;
            while (true) {
                Throwable th2 = null;
                if (i11 < abstractC8989G.f31341d.size()) {
                    C9008a c9008a = abstractC8989G.f31341d.get(i11);
                    if (!c9008a.f31454p) {
                        abstractC8989G.m12199l0(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + c9008a + " that did not use setReorderingAllowed(true)."));
                        throw null;
                    }
                    i11++;
                } else {
                    HashSet hashSet = new HashSet();
                    int i12 = iM12156C;
                    while (true) {
                        int i13 = 8;
                        int i14 = 2;
                        if (i12 >= abstractC8989G.f31341d.size()) {
                            Throwable th3 = th2;
                            ArrayDeque arrayDeque = new ArrayDeque(hashSet);
                            while (!arrayDeque.isEmpty()) {
                                ComponentCallbacksC9028o componentCallbacksC9028o = (ComponentCallbacksC9028o) arrayDeque.removeFirst();
                                if (componentCallbacksC9028o.mRetainInstance) {
                                    StringBuilder sbM3022h = C1787a.m3022h("saveBackStack(\"", str, "\") must not contain retained fragments. Found ");
                                    sbM3022h.append(hashSet.contains(componentCallbacksC9028o) ? "direct reference to retained " : "retained child ");
                                    sbM3022h.append("fragment ");
                                    sbM3022h.append(componentCallbacksC9028o);
                                    abstractC8989G.m12199l0(new IllegalArgumentException(sbM3022h.toString()));
                                    throw th3;
                                }
                                for (ComponentCallbacksC9028o componentCallbacksC9028o2 : componentCallbacksC9028o.mChildFragmentManager.f31340c.m12261e()) {
                                    if (componentCallbacksC9028o2 != null) {
                                        arrayDeque.addLast(componentCallbacksC9028o2);
                                    }
                                }
                            }
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                arrayList3.add(((ComponentCallbacksC9028o) it.next()).mWho);
                            }
                            ArrayList arrayList4 = new ArrayList(abstractC8989G.f31341d.size() - iM12156C);
                            for (int i15 = iM12156C; i15 < abstractC8989G.f31341d.size(); i15++) {
                                arrayList4.add(th3);
                            }
                            C9012c c9012c = new C9012c(arrayList3, arrayList4);
                            int size = abstractC8989G.f31341d.size() - 1;
                            while (size >= iM12156C) {
                                C9008a c9008aRemove = abstractC8989G.f31341d.remove(size);
                                C9008a c9008a2 = new C9008a(c9008aRemove);
                                ArrayList<AbstractC9000S.a> arrayList5 = c9008a2.f31439a;
                                int size2 = arrayList5.size() - 1;
                                while (size2 >= 0) {
                                    AbstractC9000S.a aVar = arrayList5.get(size2);
                                    if (aVar.f31458c) {
                                        if (aVar.f31456a == i13) {
                                            aVar.f31458c = false;
                                            arrayList5.remove(size2 - 1);
                                            size2--;
                                        } else {
                                            int i16 = aVar.f31457b.mContainerId;
                                            aVar.f31456a = i14;
                                            aVar.f31458c = false;
                                            for (int i17 = size2 - 1; i17 >= 0; i17--) {
                                                AbstractC9000S.a aVar2 = arrayList5.get(i17);
                                                if (aVar2.f31458c && aVar2.f31457b.mContainerId == i16) {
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
                                arrayList4.set(size - iM12156C, new C9010b(c9008a2));
                                c9008aRemove.f31491u = true;
                                arrayList.add(c9008aRemove);
                                arrayList2.add(Boolean.TRUE);
                                size--;
                                i13 = 8;
                                i14 = 2;
                            }
                            abstractC8989G.f31347j.put(str, c9012c);
                            return true;
                        }
                        C9008a c9008a3 = abstractC8989G.f31341d.get(i12);
                        HashSet hashSet2 = new HashSet();
                        HashSet hashSet3 = new HashSet();
                        for (AbstractC9000S.a aVar3 : c9008a3.f31439a) {
                            b10 = b10;
                            ComponentCallbacksC9028o componentCallbacksC9028o3 = aVar3.f31457b;
                            if (componentCallbacksC9028o3 != null) {
                                Throwable th4 = th2;
                                if (!aVar3.f31458c || (i10 = aVar3.f31456a) == 1 || i10 == 2 || i10 == 8) {
                                    hashSet.add(componentCallbacksC9028o3);
                                    hashSet2.add(componentCallbacksC9028o3);
                                }
                                int i18 = aVar3.f31456a;
                                if (i18 == 1 || i18 == 2) {
                                    hashSet3.add(componentCallbacksC9028o3);
                                }
                                th2 = th4;
                            }
                        }
                        byte b11 = b10;
                        Throwable th5 = th2;
                        hashSet2.removeAll(hashSet3);
                        if (!hashSet2.isEmpty()) {
                            StringBuilder sbM3022h2 = C1787a.m3022h("saveBackStack(\"", str, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                            sbM3022h2.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                            sbM3022h2.append(" in ");
                            sbM3022h2.append(c9008a3);
                            sbM3022h2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                            abstractC8989G.m12199l0(new IllegalArgumentException(sbM3022h2.toString()));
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

    /* JADX INFO: renamed from: F */
    public static ComponentCallbacksC9028o m12150F(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            ComponentCallbacksC9028o componentCallbacksC9028o = tag instanceof ComponentCallbacksC9028o ? (ComponentCallbacksC9028o) tag : null;
            if (componentCallbacksC9028o != null) {
                return componentCallbacksC9028o;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m12151M(int i10) {
        return Log.isLoggable("FragmentManager", i10);
    }

    /* JADX INFO: renamed from: N */
    public static boolean m12152N(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (componentCallbacksC9028o.mHasMenu && componentCallbacksC9028o.mMenuVisible) {
            return true;
        }
        boolean zM12152N = false;
        for (ComponentCallbacksC9028o componentCallbacksC9028o2 : componentCallbacksC9028o.mChildFragmentManager.f31340c.m12261e()) {
            if (componentCallbacksC9028o2 != null) {
                zM12152N = m12152N(componentCallbacksC9028o2);
            }
            if (zM12152N) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public static boolean m12153P(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (componentCallbacksC9028o == null) {
            return true;
        }
        AbstractC8989G abstractC8989G = componentCallbacksC9028o.mFragmentManager;
        return componentCallbacksC9028o.equals(abstractC8989G.f31362y) && m12153P(abstractC8989G.f31361x);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0231 A[PHI: r13
      0x0231: PHI (r13v10 int) = (r13v9 int), (r13v11 int) binds: [B:100:0x0221, B:105:0x022d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    /* JADX INFO: renamed from: A */
    public final void m12154A(ArrayList<C9008a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        ViewGroup viewGroup;
        ArrayList<p> arrayList3;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        boolean z12;
        int i15;
        boolean z13 = arrayList.get(i10).f31454p;
        ArrayList<ComponentCallbacksC9028o> arrayList4 = this.f31335M;
        if (arrayList4 == null) {
            this.f31335M = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        ArrayList<ComponentCallbacksC9028o> arrayList5 = this.f31335M;
        C8999Q c8999q = this.f31340c;
        arrayList5.addAll(c8999q.m12262f());
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31362y;
        int i16 = i10;
        boolean z14 = false;
        while (true) {
            int i17 = 1;
            if (i16 >= i11) {
                boolean z15 = z13;
                boolean z16 = z14;
                this.f31335M.clear();
                if (!z15 && this.f31358u >= 1) {
                    for (int i18 = i10; i18 < i11; i18++) {
                        Iterator<AbstractC9000S.a> it = arrayList.get(i18).f31439a.iterator();
                        while (it.hasNext()) {
                            ComponentCallbacksC9028o componentCallbacksC9028o2 = it.next().f31457b;
                            if (componentCallbacksC9028o2 != null && componentCallbacksC9028o2.mFragmentManager != null) {
                                c8999q.m12263g(m12188g(componentCallbacksC9028o2));
                            }
                        }
                    }
                }
                for (int i19 = i10; i19 < i11; i19++) {
                    C9008a c9008a = arrayList.get(i19);
                    if (arrayList2.get(i19).booleanValue()) {
                        c9008a.m12296g(-1);
                        ArrayList<AbstractC9000S.a> arrayList6 = c9008a.f31439a;
                        boolean z17 = true;
                        for (int size = arrayList6.size() - 1; size >= 0; size--) {
                            AbstractC9000S.a aVar = arrayList6.get(size);
                            ComponentCallbacksC9028o componentCallbacksC9028o3 = aVar.f31457b;
                            if (componentCallbacksC9028o3 != null) {
                                componentCallbacksC9028o3.mBeingSaved = c9008a.f31491u;
                                componentCallbacksC9028o3.setPopDirection(z17);
                                int i20 = c9008a.f31444f;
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
                                componentCallbacksC9028o3.setNextTransition(i21);
                                componentCallbacksC9028o3.setSharedElementNames(c9008a.f31453o, c9008a.f31452n);
                            }
                            int i23 = aVar.f31456a;
                            AbstractC8989G abstractC8989G = c9008a.f31488r;
                            switch (i23) {
                                case 1:
                                    componentCallbacksC9028o3.setAnimations(aVar.f31459d, aVar.f31460e, aVar.f31461f, aVar.f31462g);
                                    z17 = true;
                                    abstractC8989G.m12187f0(componentCallbacksC9028o3, true);
                                    abstractC8989G.m12175Z(componentCallbacksC9028o3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f31456a);
                                case 3:
                                    componentCallbacksC9028o3.setAnimations(aVar.f31459d, aVar.f31460e, aVar.f31461f, aVar.f31462g);
                                    abstractC8989G.m12176a(componentCallbacksC9028o3);
                                    z17 = true;
                                    break;
                                case 4:
                                    componentCallbacksC9028o3.setAnimations(aVar.f31459d, aVar.f31460e, aVar.f31461f, aVar.f31462g);
                                    abstractC8989G.getClass();
                                    if (m12151M(2)) {
                                        Objects.toString(componentCallbacksC9028o3);
                                    }
                                    if (componentCallbacksC9028o3.mHidden) {
                                        componentCallbacksC9028o3.mHidden = false;
                                        componentCallbacksC9028o3.mHiddenChanged = !componentCallbacksC9028o3.mHiddenChanged;
                                    }
                                    z17 = true;
                                    break;
                                case 5:
                                    componentCallbacksC9028o3.setAnimations(aVar.f31459d, aVar.f31460e, aVar.f31461f, aVar.f31462g);
                                    abstractC8989G.m12187f0(componentCallbacksC9028o3, true);
                                    if (m12151M(2)) {
                                        Objects.toString(componentCallbacksC9028o3);
                                    }
                                    if (!componentCallbacksC9028o3.mHidden) {
                                        componentCallbacksC9028o3.mHidden = true;
                                        componentCallbacksC9028o3.mHiddenChanged = !componentCallbacksC9028o3.mHiddenChanged;
                                        abstractC8989G.m12197k0(componentCallbacksC9028o3);
                                    }
                                    z17 = true;
                                    break;
                                case 6:
                                    componentCallbacksC9028o3.setAnimations(aVar.f31459d, aVar.f31460e, aVar.f31461f, aVar.f31462g);
                                    abstractC8989G.m12182d(componentCallbacksC9028o3);
                                    z17 = true;
                                    break;
                                case 7:
                                    componentCallbacksC9028o3.setAnimations(aVar.f31459d, aVar.f31460e, aVar.f31461f, aVar.f31462g);
                                    abstractC8989G.m12187f0(componentCallbacksC9028o3, true);
                                    abstractC8989G.m12190h(componentCallbacksC9028o3);
                                    z17 = true;
                                    break;
                                case 8:
                                    abstractC8989G.m12195j0(null);
                                    z17 = true;
                                    break;
                                case 9:
                                    abstractC8989G.m12195j0(componentCallbacksC9028o3);
                                    z17 = true;
                                    break;
                                case 10:
                                    abstractC8989G.m12193i0(componentCallbacksC9028o3, aVar.f31463h);
                                    z17 = true;
                                    break;
                            }
                        }
                    } else {
                        c9008a.m12296g(1);
                        ArrayList<AbstractC9000S.a> arrayList7 = c9008a.f31439a;
                        int size2 = arrayList7.size();
                        for (int i24 = 0; i24 < size2; i24++) {
                            AbstractC9000S.a aVar2 = arrayList7.get(i24);
                            ComponentCallbacksC9028o componentCallbacksC9028o4 = aVar2.f31457b;
                            if (componentCallbacksC9028o4 != null) {
                                componentCallbacksC9028o4.mBeingSaved = c9008a.f31491u;
                                componentCallbacksC9028o4.setPopDirection(false);
                                componentCallbacksC9028o4.setNextTransition(c9008a.f31444f);
                                componentCallbacksC9028o4.setSharedElementNames(c9008a.f31452n, c9008a.f31453o);
                            }
                            int i25 = aVar2.f31456a;
                            AbstractC8989G abstractC8989G2 = c9008a.f31488r;
                            switch (i25) {
                                case 1:
                                    componentCallbacksC9028o4.setAnimations(aVar2.f31459d, aVar2.f31460e, aVar2.f31461f, aVar2.f31462g);
                                    abstractC8989G2.m12187f0(componentCallbacksC9028o4, false);
                                    abstractC8989G2.m12176a(componentCallbacksC9028o4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar2.f31456a);
                                case 3:
                                    componentCallbacksC9028o4.setAnimations(aVar2.f31459d, aVar2.f31460e, aVar2.f31461f, aVar2.f31462g);
                                    abstractC8989G2.m12175Z(componentCallbacksC9028o4);
                                    break;
                                case 4:
                                    componentCallbacksC9028o4.setAnimations(aVar2.f31459d, aVar2.f31460e, aVar2.f31461f, aVar2.f31462g);
                                    abstractC8989G2.getClass();
                                    if (m12151M(2)) {
                                        Objects.toString(componentCallbacksC9028o4);
                                    }
                                    if (!componentCallbacksC9028o4.mHidden) {
                                        componentCallbacksC9028o4.mHidden = true;
                                        componentCallbacksC9028o4.mHiddenChanged = !componentCallbacksC9028o4.mHiddenChanged;
                                        abstractC8989G2.m12197k0(componentCallbacksC9028o4);
                                    }
                                    break;
                                case 5:
                                    componentCallbacksC9028o4.setAnimations(aVar2.f31459d, aVar2.f31460e, aVar2.f31461f, aVar2.f31462g);
                                    abstractC8989G2.m12187f0(componentCallbacksC9028o4, false);
                                    if (m12151M(2)) {
                                        Objects.toString(componentCallbacksC9028o4);
                                    }
                                    if (componentCallbacksC9028o4.mHidden) {
                                        componentCallbacksC9028o4.mHidden = false;
                                        componentCallbacksC9028o4.mHiddenChanged = !componentCallbacksC9028o4.mHiddenChanged;
                                    }
                                    break;
                                case 6:
                                    componentCallbacksC9028o4.setAnimations(aVar2.f31459d, aVar2.f31460e, aVar2.f31461f, aVar2.f31462g);
                                    abstractC8989G2.m12190h(componentCallbacksC9028o4);
                                    break;
                                case 7:
                                    componentCallbacksC9028o4.setAnimations(aVar2.f31459d, aVar2.f31460e, aVar2.f31461f, aVar2.f31462g);
                                    abstractC8989G2.m12187f0(componentCallbacksC9028o4, false);
                                    abstractC8989G2.m12182d(componentCallbacksC9028o4);
                                    break;
                                case 8:
                                    abstractC8989G2.m12195j0(componentCallbacksC9028o4);
                                    break;
                                case 9:
                                    abstractC8989G2.m12195j0(null);
                                    break;
                                case 10:
                                    abstractC8989G2.m12193i0(componentCallbacksC9028o4, aVar2.f31464i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = arrayList2.get(i11 - 1).booleanValue();
                if (z16 && (arrayList3 = this.f31350m) != null && !arrayList3.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (C9008a c9008a2 : arrayList) {
                        HashSet hashSet = new HashSet();
                        for (int i26 = 0; i26 < c9008a2.f31439a.size(); i26++) {
                            ComponentCallbacksC9028o componentCallbacksC9028o5 = c9008a2.f31439a.get(i26).f31457b;
                            if (componentCallbacksC9028o5 != null && c9008a2.f31445g) {
                                hashSet.add(componentCallbacksC9028o5);
                            }
                        }
                        linkedHashSet.addAll(hashSet);
                    }
                    for (p pVar : this.f31350m) {
                        Iterator it2 = linkedHashSet.iterator();
                        while (it2.hasNext()) {
                            pVar.mo12229b((ComponentCallbacksC9028o) it2.next(), zBooleanValue);
                        }
                    }
                    for (p pVar2 : this.f31350m) {
                        Iterator it3 = linkedHashSet.iterator();
                        while (it3.hasNext()) {
                            pVar2.mo12228a((ComponentCallbacksC9028o) it3.next(), zBooleanValue);
                        }
                    }
                }
                for (int i27 = i10; i27 < i11; i27++) {
                    C9008a c9008a3 = arrayList.get(i27);
                    if (zBooleanValue) {
                        for (int size3 = c9008a3.f31439a.size() - 1; size3 >= 0; size3--) {
                            ComponentCallbacksC9028o componentCallbacksC9028o6 = c9008a3.f31439a.get(size3).f31457b;
                            if (componentCallbacksC9028o6 != null) {
                                m12188g(componentCallbacksC9028o6).m12252i();
                            }
                        }
                    } else {
                        Iterator<AbstractC9000S.a> it4 = c9008a3.f31439a.iterator();
                        while (it4.hasNext()) {
                            ComponentCallbacksC9028o componentCallbacksC9028o7 = it4.next().f31457b;
                            if (componentCallbacksC9028o7 != null) {
                                m12188g(componentCallbacksC9028o7).m12252i();
                            }
                        }
                    }
                }
                m12167R(this.f31358u, true);
                HashSet<AbstractC9015d0> hashSet2 = new HashSet();
                for (int i28 = i10; i28 < i11; i28++) {
                    Iterator<AbstractC9000S.a> it5 = arrayList.get(i28).f31439a.iterator();
                    while (it5.hasNext()) {
                        ComponentCallbacksC9028o componentCallbacksC9028o8 = it5.next().f31457b;
                        if (componentCallbacksC9028o8 != null && (viewGroup = componentCallbacksC9028o8.mContainer) != null) {
                            hashSet2.add(AbstractC9015d0.m12309f(viewGroup, this));
                        }
                    }
                }
                for (AbstractC9015d0 abstractC9015d0 : hashSet2) {
                    abstractC9015d0.f31517d = zBooleanValue;
                    abstractC9015d0.m12315g();
                    abstractC9015d0.m12312c();
                }
                for (int i29 = i10; i29 < i11; i29++) {
                    C9008a c9008a4 = arrayList.get(i29);
                    if (arrayList2.get(i29).booleanValue() && c9008a4.f31490t >= 0) {
                        c9008a4.f31490t = -1;
                    }
                    if (c9008a4.f31455q != null) {
                        for (int i30 = 0; i30 < c9008a4.f31455q.size(); i30++) {
                            c9008a4.f31455q.get(i30).run();
                        }
                        c9008a4.f31455q = null;
                    }
                }
                if (!z16 || this.f31350m == null) {
                    return;
                }
                for (int i31 = 0; i31 < this.f31350m.size(); i31++) {
                    this.f31350m.get(i31).mo5665c();
                }
                return;
            }
            C9008a c9008a5 = arrayList.get(i16);
            if (arrayList2.get(i16).booleanValue()) {
                z10 = z13;
                i12 = i16;
                z11 = z14;
                int i32 = 1;
                ArrayList<ComponentCallbacksC9028o> arrayList8 = this.f31335M;
                ArrayList<AbstractC9000S.a> arrayList9 = c9008a5.f31439a;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    AbstractC9000S.a aVar3 = arrayList9.get(size4);
                    int i33 = aVar3.f31456a;
                    if (i33 == i32) {
                        arrayList8.remove(aVar3.f31457b);
                    } else if (i33 != 3) {
                        switch (i33) {
                            case 6:
                                arrayList8.add(aVar3.f31457b);
                                break;
                            case 7:
                                arrayList8.remove(aVar3.f31457b);
                                break;
                            case 8:
                                componentCallbacksC9028o = null;
                                break;
                            case 9:
                                componentCallbacksC9028o = aVar3.f31457b;
                                break;
                            case 10:
                                aVar3.f31464i = aVar3.f31463h;
                                break;
                        }
                    } else {
                        arrayList8.add(aVar3.f31457b);
                    }
                    size4--;
                    i32 = 1;
                }
            } else {
                ArrayList<ComponentCallbacksC9028o> arrayList10 = this.f31335M;
                int i34 = 0;
                while (true) {
                    ArrayList<AbstractC9000S.a> arrayList11 = c9008a5.f31439a;
                    if (i34 < arrayList11.size()) {
                        AbstractC9000S.a aVar4 = arrayList11.get(i34);
                        int i35 = aVar4.f31456a;
                        if (i35 != i17) {
                            if (i35 != 2) {
                                if (i35 == 3 || i35 == 6) {
                                    z13 = z13;
                                    arrayList10.remove(aVar4.f31457b);
                                    ComponentCallbacksC9028o componentCallbacksC9028o9 = aVar4.f31457b;
                                    if (componentCallbacksC9028o9 == componentCallbacksC9028o) {
                                        arrayList11.add(i34, new AbstractC9000S.a(componentCallbacksC9028o9, 9));
                                        i34++;
                                        i14 = i16;
                                        z12 = z14;
                                        i13 = 1;
                                        componentCallbacksC9028o = null;
                                    }
                                } else if (i35 == 7) {
                                    i13 = 1;
                                } else if (i35 != 8) {
                                    z13 = z13;
                                } else {
                                    z13 = z13;
                                    arrayList11.add(i34, new AbstractC9000S.a(9, componentCallbacksC9028o, 0));
                                    aVar4.f31458c = true;
                                    i34++;
                                    componentCallbacksC9028o = aVar4.f31457b;
                                }
                                i14 = i16;
                                z12 = z14;
                                i13 = 1;
                            } else {
                                z13 = z13;
                                ComponentCallbacksC9028o componentCallbacksC9028o10 = aVar4.f31457b;
                                int i36 = componentCallbacksC9028o10.mContainerId;
                                int size5 = arrayList10.size() - 1;
                                boolean z18 = false;
                                while (size5 >= 0) {
                                    int i37 = i16;
                                    ComponentCallbacksC9028o componentCallbacksC9028o11 = arrayList10.get(size5);
                                    boolean z19 = z14;
                                    if (componentCallbacksC9028o11.mContainerId != i36) {
                                        i36 = i36;
                                    } else if (componentCallbacksC9028o11 == componentCallbacksC9028o10) {
                                        i36 = i36;
                                        z18 = true;
                                    } else {
                                        if (componentCallbacksC9028o11 == componentCallbacksC9028o) {
                                            i15 = 0;
                                            arrayList11.add(i34, new AbstractC9000S.a(9, componentCallbacksC9028o11, 0));
                                            i34++;
                                            componentCallbacksC9028o = null;
                                        } else {
                                            i15 = 0;
                                        }
                                        AbstractC9000S.a aVar5 = new AbstractC9000S.a(3, componentCallbacksC9028o11, i15);
                                        aVar5.f31459d = aVar4.f31459d;
                                        aVar5.f31461f = aVar4.f31461f;
                                        aVar5.f31460e = aVar4.f31460e;
                                        aVar5.f31462g = aVar4.f31462g;
                                        arrayList11.add(i34, aVar5);
                                        arrayList10.remove(componentCallbacksC9028o11);
                                        i34++;
                                        componentCallbacksC9028o = componentCallbacksC9028o;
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
                                    aVar4.f31456a = 1;
                                    aVar4.f31458c = true;
                                    arrayList10.add(componentCallbacksC9028o10);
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
                        arrayList10.add(aVar4.f31457b);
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
            z14 = z11 || c9008a5.f31445g;
            i16 = i12 + 1;
            z13 = z10;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m12155B() {
        m12213y(true);
        m12159G();
    }

    /* JADX INFO: renamed from: C */
    public final int m12156C(int i10, String str, boolean z10) {
        ArrayList<C9008a> arrayList = this.f31341d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f31341d.size() - 1;
        }
        int size = this.f31341d.size() - 1;
        while (size >= 0) {
            C9008a c9008a = this.f31341d.get(size);
            if ((str != null && str.equals(c9008a.f31447i)) || (i10 >= 0 && i10 == c9008a.f31490t)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f31341d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C9008a c9008a2 = this.f31341d.get(size - 1);
            if ((str == null || !str.equals(c9008a2.f31447i)) && (i10 < 0 || i10 != c9008a2.f31490t)) {
                break;
            }
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: D */
    public final ComponentCallbacksC9028o m12157D(int i10) {
        C8999Q c8999q = this.f31340c;
        ArrayList<ComponentCallbacksC9028o> arrayList = c8999q.f31435a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ComponentCallbacksC9028o componentCallbacksC9028o = arrayList.get(size);
            if (componentCallbacksC9028o != null && componentCallbacksC9028o.mFragmentId == i10) {
                return componentCallbacksC9028o;
            }
        }
        for (C8997O c8997o : c8999q.f31436b.values()) {
            if (c8997o != null) {
                ComponentCallbacksC9028o componentCallbacksC9028o2 = c8997o.f31424c;
                if (componentCallbacksC9028o2.mFragmentId == i10) {
                    return componentCallbacksC9028o2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public final ComponentCallbacksC9028o m12158E(String str) {
        C8999Q c8999q = this.f31340c;
        if (str != null) {
            ArrayList<ComponentCallbacksC9028o> arrayList = c8999q.f31435a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ComponentCallbacksC9028o componentCallbacksC9028o = arrayList.get(size);
                if (componentCallbacksC9028o != null && str.equals(componentCallbacksC9028o.mTag)) {
                    return componentCallbacksC9028o;
                }
            }
        }
        if (str == null) {
            c8999q.getClass();
            return null;
        }
        for (C8997O c8997o : c8999q.f31436b.values()) {
            if (c8997o != null) {
                ComponentCallbacksC9028o componentCallbacksC9028o2 = c8997o.f31424c;
                if (str.equals(componentCallbacksC9028o2.mTag)) {
                    return componentCallbacksC9028o2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public final void m12159G() {
        for (AbstractC9015d0 abstractC9015d0 : m12186f()) {
            if (abstractC9015d0.f31518e) {
                m12151M(2);
                abstractC9015d0.f31518e = false;
                abstractC9015d0.m12312c();
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final int m12160H() {
        ArrayList<C9008a> arrayList = this.f31341d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: I */
    public final ComponentCallbacksC9028o m12161I(String str, Bundle bundle) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        ComponentCallbacksC9028o componentCallbacksC9028oM12258b = this.f31340c.m12258b(string);
        if (componentCallbacksC9028oM12258b != null) {
            return componentCallbacksC9028oM12258b;
        }
        m12199l0(new IllegalStateException(C2802w1.m4655d("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw null;
    }

    /* JADX INFO: renamed from: J */
    public final ViewGroup m12162J(ComponentCallbacksC9028o componentCallbacksC9028o) {
        ViewGroup viewGroup = componentCallbacksC9028o.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (componentCallbacksC9028o.mContainerId <= 0 || !this.f31360w.mo12147f()) {
            return null;
        }
        View viewMo12146c = this.f31360w.mo12146c(componentCallbacksC9028o.mContainerId);
        if (viewMo12146c instanceof ViewGroup) {
            return (ViewGroup) viewMo12146c;
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public final C9037x m12163K() {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31361x;
        return componentCallbacksC9028o != null ? componentCallbacksC9028o.mFragmentManager.m12163K() : this.f31363z;
    }

    /* JADX INFO: renamed from: L */
    public final InterfaceC9017e0 m12164L() {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31361x;
        return componentCallbacksC9028o != null ? componentCallbacksC9028o.mFragmentManager.m12164L() : this.f31323A;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m12165O() {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31361x;
        if (componentCallbacksC9028o == null) {
            return true;
        }
        return componentCallbacksC9028o.isAdded() && this.f31361x.getParentFragmentManager().m12165O();
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m12166Q() {
        return this.f31329G || this.f31330H;
    }

    /* JADX INFO: renamed from: R */
    public final void m12167R(int i10, boolean z10) {
        HashMap<String, C8997O> map;
        AbstractC9038y<?> abstractC9038y;
        if (this.f31359v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f31358u) {
            this.f31358u = i10;
            C8999Q c8999q = this.f31340c;
            Iterator<ComponentCallbacksC9028o> it = c8999q.f31435a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = c8999q.f31436b;
                if (!zHasNext) {
                    break;
                }
                C8997O c8997o = map.get(it.next().mWho);
                if (c8997o != null) {
                    c8997o.m12252i();
                }
            }
            for (C8997O c8997o2 : map.values()) {
                if (c8997o2 != null) {
                    c8997o2.m12252i();
                    ComponentCallbacksC9028o componentCallbacksC9028o = c8997o2.f31424c;
                    if (componentCallbacksC9028o.mRemoving && !componentCallbacksC9028o.isInBackStack()) {
                        if (componentCallbacksC9028o.mBeingSaved && !c8999q.f31437c.containsKey(componentCallbacksC9028o.mWho)) {
                            c8999q.m12265i(componentCallbacksC9028o.mWho, c8997o2.m12255l());
                        }
                        c8999q.m12264h(c8997o2);
                    }
                }
            }
            for (C8997O c8997o3 : c8999q.m12260d()) {
                ComponentCallbacksC9028o componentCallbacksC9028o2 = c8997o3.f31424c;
                if (componentCallbacksC9028o2.mDeferStart) {
                    if (this.f31339b) {
                        this.f31332J = true;
                    } else {
                        componentCallbacksC9028o2.mDeferStart = false;
                        c8997o3.m12252i();
                    }
                }
            }
            if (this.f31328F && (abstractC9038y = this.f31359v) != null && this.f31358u == 7) {
                abstractC9038y.mo12348l();
                this.f31328F = false;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m12168S() {
        if (this.f31359v == null) {
            return;
        }
        this.f31329G = false;
        this.f31330H = false;
        this.f31336N.f31403f = false;
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null) {
                componentCallbacksC9028o.noteStateNotSaved();
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m12169T() {
        m12211w(new r(null, -1, 0), false);
    }

    /* JADX INFO: renamed from: U */
    public final boolean m12170U() {
        return m12171V(-1, 0);
    }

    /* JADX INFO: renamed from: V */
    public final boolean m12171V(int i10, int i11) {
        m12213y(false);
        m12212x(true);
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31362y;
        if (componentCallbacksC9028o != null && i10 < 0 && componentCallbacksC9028o.getChildFragmentManager().m12170U()) {
            return true;
        }
        boolean zM12172W = m12172W(this.f31333K, this.f31334L, null, i10, i11);
        if (zM12172W) {
            this.f31339b = true;
            try {
                m12177a0(this.f31333K, this.f31334L);
                m12184e();
            } catch (Throwable th2) {
                m12184e();
                throw th2;
            }
        }
        m12201m0();
        boolean z10 = this.f31332J;
        C8999Q c8999q = this.f31340c;
        if (z10) {
            this.f31332J = false;
            for (C8997O c8997o : c8999q.m12260d()) {
                ComponentCallbacksC9028o componentCallbacksC9028o2 = c8997o.f31424c;
                if (componentCallbacksC9028o2.mDeferStart) {
                    if (this.f31339b) {
                        this.f31332J = true;
                    } else {
                        componentCallbacksC9028o2.mDeferStart = false;
                        c8997o.m12252i();
                    }
                }
            }
        }
        c8999q.f31436b.values().removeAll(Collections.singleton(null));
        return zM12172W;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m12172W(ArrayList<C9008a> arrayList, ArrayList<Boolean> arrayList2, String str, int i10, int i11) {
        int iM12156C = m12156C(i10, str, (i11 & 1) != 0);
        if (iM12156C < 0) {
            return false;
        }
        for (int size = this.f31341d.size() - 1; size >= iM12156C; size--) {
            arrayList.add(this.f31341d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: X */
    public final void m12173X(Bundle bundle, ComponentCallbacksC9028o componentCallbacksC9028o, String str) {
        if (componentCallbacksC9028o.mFragmentManager == this) {
            bundle.putString(str, componentCallbacksC9028o.mWho);
        } else {
            m12199l0(new IllegalStateException(C0001b.m4d("Fragment ", componentCallbacksC9028o, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m12174Y(m mVar, boolean z10) {
        this.f31351n.f31305a.add(new C8978A.a(mVar, z10));
    }

    /* JADX INFO: renamed from: Z */
    public final void m12175Z(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (m12151M(2)) {
            Objects.toString(componentCallbacksC9028o);
        }
        boolean zIsInBackStack = componentCallbacksC9028o.isInBackStack();
        if (componentCallbacksC9028o.mDetached && zIsInBackStack) {
            return;
        }
        C8999Q c8999q = this.f31340c;
        synchronized (c8999q.f31435a) {
            c8999q.f31435a.remove(componentCallbacksC9028o);
        }
        componentCallbacksC9028o.mAdded = false;
        if (m12152N(componentCallbacksC9028o)) {
            this.f31328F = true;
        }
        componentCallbacksC9028o.mRemoving = true;
        m12197k0(componentCallbacksC9028o);
    }

    /* JADX INFO: renamed from: a */
    public final C8997O m12176a(ComponentCallbacksC9028o componentCallbacksC9028o) {
        String str = componentCallbacksC9028o.mPreviousWho;
        if (str != null) {
            C7386b.m9835c(componentCallbacksC9028o, str);
        }
        if (m12151M(2)) {
            componentCallbacksC9028o.toString();
        }
        C8997O c8997oM12188g = m12188g(componentCallbacksC9028o);
        componentCallbacksC9028o.mFragmentManager = this;
        C8999Q c8999q = this.f31340c;
        c8999q.m12263g(c8997oM12188g);
        if (!componentCallbacksC9028o.mDetached) {
            c8999q.m12257a(componentCallbacksC9028o);
            componentCallbacksC9028o.mRemoving = false;
            if (componentCallbacksC9028o.mView == null) {
                componentCallbacksC9028o.mHiddenChanged = false;
            }
            if (m12152N(componentCallbacksC9028o)) {
                this.f31328F = true;
            }
        }
        return c8997oM12188g;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m12177a0(ArrayList<C9008a> arrayList, ArrayList<Boolean> arrayList2) {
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
            if (!arrayList.get(i10).f31454p) {
                if (i11 != i10) {
                    m12154A(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f31454p) {
                        i11++;
                    }
                }
                m12154A(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            m12154A(arrayList, arrayList2, i11, size);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12178b(p pVar) {
        if (this.f31350m == null) {
            this.f31350m = new ArrayList<>();
        }
        this.f31350m.add(pVar);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m12179b0(Bundle bundle) {
        C8978A c8978a;
        C8997O c8997o;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f31359v.f31623b.getClassLoader());
                this.f31348k.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f31359v.f31623b.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        C8999Q c8999q = this.f31340c;
        HashMap<String, Bundle> map2 = c8999q.f31437c;
        map2.clear();
        map2.putAll(map);
        C8991I c8991i = (C8991I) bundle.getParcelable("state");
        if (c8991i == null) {
            return;
        }
        HashMap<String, C8997O> map3 = c8999q.f31436b;
        map3.clear();
        Iterator<String> it = c8991i.f31389a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c8978a = this.f31351n;
            if (!zHasNext) {
                break;
            }
            Bundle bundleM12265i = c8999q.m12265i(it.next(), null);
            if (bundleM12265i != null) {
                ComponentCallbacksC9028o componentCallbacksC9028o = this.f31336N.f31398a.get(((C8996N) bundleM12265i.getParcelable("state")).f31410b);
                if (componentCallbacksC9028o != null) {
                    if (m12151M(2)) {
                        componentCallbacksC9028o.toString();
                    }
                    c8997o = new C8997O(c8978a, c8999q, componentCallbacksC9028o, bundleM12265i);
                } else {
                    c8997o = new C8997O(this.f31351n, this.f31340c, this.f31359v.f31623b.getClassLoader(), m12163K(), bundleM12265i);
                }
                ComponentCallbacksC9028o componentCallbacksC9028o2 = c8997o.f31424c;
                componentCallbacksC9028o2.mSavedFragmentState = bundleM12265i;
                componentCallbacksC9028o2.mFragmentManager = this;
                if (m12151M(2)) {
                    componentCallbacksC9028o2.toString();
                }
                c8997o.m12253j(this.f31359v.f31623b.getClassLoader());
                c8999q.m12263g(c8997o);
                c8997o.f31426e = this.f31358u;
            }
        }
        C8992J c8992j = this.f31336N;
        c8992j.getClass();
        for (ComponentCallbacksC9028o componentCallbacksC9028o3 : new ArrayList(c8992j.f31398a.values())) {
            if (map3.get(componentCallbacksC9028o3.mWho) == null) {
                if (m12151M(2)) {
                    componentCallbacksC9028o3.toString();
                    Objects.toString(c8991i.f31389a);
                }
                this.f31336N.m12233c(componentCallbacksC9028o3);
                componentCallbacksC9028o3.mFragmentManager = this;
                C8997O c8997o2 = new C8997O(c8978a, c8999q, componentCallbacksC9028o3);
                c8997o2.f31426e = 1;
                c8997o2.m12252i();
                componentCallbacksC9028o3.mRemoving = true;
                c8997o2.m12252i();
            }
        }
        ArrayList<String> arrayList = c8991i.f31390b;
        c8999q.f31435a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                ComponentCallbacksC9028o componentCallbacksC9028oM12258b = c8999q.m12258b(str3);
                if (componentCallbacksC9028oM12258b == null) {
                    throw new IllegalStateException(C1364j.m2297c("No instantiated fragment for (", str3, ")"));
                }
                if (m12151M(2)) {
                    componentCallbacksC9028oM12258b.toString();
                }
                c8999q.m12257a(componentCallbacksC9028oM12258b);
            }
        }
        if (c8991i.f31391c != null) {
            this.f31341d = new ArrayList<>(c8991i.f31391c.length);
            int i10 = 0;
            while (true) {
                C9010b[] c9010bArr = c8991i.f31391c;
                if (i10 >= c9010bArr.length) {
                    break;
                }
                C9010b c9010b = c9010bArr[i10];
                c9010b.getClass();
                C9008a c9008a = new C9008a(this);
                c9010b.m12307a(c9008a);
                c9008a.f31490t = c9010b.f31499g;
                int i11 = 0;
                while (true) {
                    ArrayList<String> arrayList2 = c9010b.f31494b;
                    if (i11 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = arrayList2.get(i11);
                    if (str4 != null) {
                        c9008a.f31439a.get(i11).f31457b = c8999q.m12258b(str4);
                    }
                    i11++;
                }
                c9008a.m12296g(1);
                if (m12151M(2)) {
                    c9008a.toString();
                    PrintWriter printWriter = new PrintWriter(new C9011b0());
                    c9008a.m12300k("  ", printWriter, false);
                    printWriter.close();
                }
                this.f31341d.add(c9008a);
                i10++;
            }
        } else {
            this.f31341d = null;
        }
        this.f31346i.set(c8991i.f31392d);
        String str5 = c8991i.f31393e;
        if (str5 != null) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12258b2 = c8999q.m12258b(str5);
            this.f31362y = componentCallbacksC9028oM12258b2;
            m12206r(componentCallbacksC9028oM12258b2);
        }
        ArrayList<String> arrayList3 = c8991i.f31394f;
        if (arrayList3 != null) {
            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                this.f31347j.put(arrayList3.get(i12), c8991i.f31395g.get(i12));
            }
        }
        this.f31327E = new ArrayDeque<>(c8991i.f31396h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    /* JADX INFO: renamed from: c */
    public final void m12180c(AbstractC9038y<?> abstractC9038y, AbstractC9035v abstractC9035v, ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (this.f31359v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f31359v = abstractC9038y;
        this.f31360w = abstractC9035v;
        this.f31361x = componentCallbacksC9028o;
        CopyOnWriteArrayList<InterfaceC8993K> copyOnWriteArrayList = this.f31352o;
        if (componentCallbacksC9028o != null) {
            copyOnWriteArrayList.add(new h(componentCallbacksC9028o));
        } else if (abstractC9038y instanceof InterfaceC8993K) {
            copyOnWriteArrayList.add((InterfaceC8993K) abstractC9038y);
        }
        if (this.f31361x != null) {
            m12201m0();
        }
        if (abstractC9038y instanceof InterfaceC18185C) {
            InterfaceC18185C interfaceC18185C = (InterfaceC18185C) abstractC9038y;
            C18214y c18214yMo12349m0 = interfaceC18185C.mo12349m0();
            this.f31344g = c18214yMo12349m0;
            InterfaceC9131C interfaceC9131C = interfaceC18185C;
            if (componentCallbacksC9028o != null) {
                interfaceC9131C = componentCallbacksC9028o;
            }
            c18214yMo12349m0.m24231a(interfaceC9131C, this.f31345h);
        }
        if (componentCallbacksC9028o != null) {
            C8992J c8992j = componentCallbacksC9028o.mFragmentManager.f31336N;
            HashMap<String, C8992J> map = c8992j.f31399b;
            C8992J c8992j2 = map.get(componentCallbacksC9028o.mWho);
            if (c8992j2 == null) {
                c8992j2 = new C8992J(c8992j.f31401d);
                map.put(componentCallbacksC9028o.mWho, c8992j2);
            }
            this.f31336N = c8992j2;
        } else if (abstractC9038y instanceof InterfaceC9169g0) {
            C9167f0 store = ((InterfaceC9169g0) abstractC9038y).getViewModelStore();
            C8992J.a aVar = C8992J.f31397g;
            C19981l.m26525g(store, "store");
            AbstractC23015a.a defaultCreationExtras = AbstractC23015a.a.f76903b;
            C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
            C23411d c23411d = new C23411d(store, aVar, defaultCreationExtras);
            InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(C8992J.class);
            String strMo26514h = interfaceC23815dM27454k.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f31336N = (C8992J) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        } else {
            this.f31336N = new C8992J(false);
        }
        this.f31336N.f31403f = m12166Q();
        this.f31340c.f31438d = this.f31336N;
        Object obj = this.f31359v;
        if ((obj instanceof InterfaceC19679e) && componentCallbacksC9028o == null) {
            C19677c savedStateRegistry = ((InterfaceC19679e) obj).getSavedStateRegistry();
            savedStateRegistry.m26260c("android:support:fragments", new C19677c.b() { // from class: androidx.fragment.app.F
                @Override // p728k5.C19677c.b
                /* JADX INFO: renamed from: a */
                public final Bundle mo12148a() {
                    return this.f31318a.m12181c0();
                }
            });
            Bundle bundleM26258a = savedStateRegistry.m26258a("android:support:fragments");
            if (bundleM26258a != null) {
                m12179b0(bundleM26258a);
            }
        }
        Object obj2 = this.f31359v;
        if (obj2 instanceof InterfaceC18840i) {
            AbstractC18836e abstractC18836eMo12342e = ((InterfaceC18840i) obj2).mo12342e();
            String strM5e = C0001b.m5e("FragmentManager:", componentCallbacksC9028o != null ? C2446B.m3847a(new StringBuilder(), componentCallbacksC9028o.mWho, ":") : "");
            this.f31324B = abstractC18836eMo12342e.m25083d(C0002c.m10d(strM5e, "StartActivityForResult"), new C19026f(), new i());
            this.f31325C = abstractC18836eMo12342e.m25083d(C0002c.m10d(strM5e, "StartIntentSenderForResult"), new l(), new j());
            this.f31326D = abstractC18836eMo12342e.m25083d(C0002c.m10d(strM5e, "RequestPermissions"), new C19024d(), new a());
        }
        Object obj3 = this.f31359v;
        if (obj3 instanceof InterfaceC20118b) {
            ((InterfaceC20118b) obj3).mo12339F(this.f31353p);
        }
        Object obj4 = this.f31359v;
        if (obj4 instanceof InterfaceC20119c) {
            ((InterfaceC20119c) obj4).mo12352y(this.f31354q);
        }
        Object obj5 = this.f31359v;
        if (obj5 instanceof InterfaceC19658r) {
            ((InterfaceC19658r) obj5).mo12351s(this.f31355r);
        }
        Object obj6 = this.f31359v;
        if (obj6 instanceof InterfaceC19659s) {
            ((InterfaceC19659s) obj6).mo12338D(this.f31356s);
        }
        Object obj7 = this.f31359v;
        if ((obj7 instanceof InterfaceC24886h) && componentCallbacksC9028o == null) {
            ((InterfaceC24886h) obj7).mo11345z(this.f31357t);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final Bundle m12181c0() {
        C9010b[] c9010bArr;
        ArrayList<String> arrayList;
        int size;
        Bundle bundle = new Bundle();
        m12159G();
        Iterator it = m12186f().iterator();
        while (it.hasNext()) {
            ((AbstractC9015d0) it.next()).m12314e();
        }
        m12213y(true);
        this.f31329G = true;
        this.f31336N.f31403f = true;
        C8999Q c8999q = this.f31340c;
        c8999q.getClass();
        HashMap<String, C8997O> map = c8999q.f31436b;
        ArrayList<String> arrayList2 = new ArrayList<>(map.size());
        for (C8997O c8997o : map.values()) {
            if (c8997o != null) {
                ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
                c8999q.m12265i(componentCallbacksC9028o.mWho, c8997o.m12255l());
                arrayList2.add(componentCallbacksC9028o.mWho);
                if (m12151M(2)) {
                    componentCallbacksC9028o.toString();
                    Objects.toString(componentCallbacksC9028o.mSavedFragmentState);
                }
            }
        }
        HashMap<String, Bundle> map2 = this.f31340c.f31437c;
        if (map2.isEmpty()) {
            m12151M(2);
            return bundle;
        }
        C8999Q c8999q2 = this.f31340c;
        synchronized (c8999q2.f31435a) {
            try {
                c9010bArr = null;
                if (c8999q2.f31435a.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList<>(c8999q2.f31435a.size());
                    for (ComponentCallbacksC9028o componentCallbacksC9028o2 : c8999q2.f31435a) {
                        arrayList.add(componentCallbacksC9028o2.mWho);
                        if (m12151M(2)) {
                            componentCallbacksC9028o2.toString();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList<C9008a> arrayList3 = this.f31341d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            c9010bArr = new C9010b[size];
            for (int i10 = 0; i10 < size; i10++) {
                c9010bArr[i10] = new C9010b(this.f31341d.get(i10));
                if (m12151M(2)) {
                    Objects.toString(this.f31341d.get(i10));
                }
            }
        }
        C8991I c8991i = new C8991I();
        c8991i.f31389a = arrayList2;
        c8991i.f31390b = arrayList;
        c8991i.f31391c = c9010bArr;
        c8991i.f31392d = this.f31346i.get();
        ComponentCallbacksC9028o componentCallbacksC9028o3 = this.f31362y;
        if (componentCallbacksC9028o3 != null) {
            c8991i.f31393e = componentCallbacksC9028o3.mWho;
        }
        c8991i.f31394f.addAll(this.f31347j.keySet());
        c8991i.f31395g.addAll(this.f31347j.values());
        c8991i.f31396h = new ArrayList<>(this.f31327E);
        bundle.putParcelable("state", c8991i);
        for (String str : this.f31348k.keySet()) {
            bundle.putBundle(C0001b.m5e("result_", str), this.f31348k.get(str));
        }
        for (String str2 : map2.keySet()) {
            bundle.putBundle(C0001b.m5e("fragment_", str2), map2.get(str2));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public final void m12182d(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (m12151M(2)) {
            Objects.toString(componentCallbacksC9028o);
        }
        if (componentCallbacksC9028o.mDetached) {
            componentCallbacksC9028o.mDetached = false;
            if (componentCallbacksC9028o.mAdded) {
                return;
            }
            this.f31340c.m12257a(componentCallbacksC9028o);
            if (m12151M(2)) {
                componentCallbacksC9028o.toString();
            }
            if (m12152N(componentCallbacksC9028o)) {
                this.f31328F = true;
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final ComponentCallbacksC9028o.n m12183d0(ComponentCallbacksC9028o componentCallbacksC9028o) {
        C8997O c8997o = this.f31340c.f31436b.get(componentCallbacksC9028o.mWho);
        if (c8997o == null || !c8997o.f31424c.equals(componentCallbacksC9028o)) {
            m12199l0(new IllegalStateException(C0001b.m4d("Fragment ", componentCallbacksC9028o, " is not currently in the FragmentManager")));
            throw null;
        }
        if (c8997o.f31424c.mState > -1) {
            return new ComponentCallbacksC9028o.n(c8997o.m12255l());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m12184e() {
        this.f31339b = false;
        this.f31334L.clear();
        this.f31333K.clear();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m12185e0() {
        synchronized (this.f31338a) {
            try {
                if (this.f31338a.size() == 1) {
                    this.f31359v.f31624c.removeCallbacks(this.f31337O);
                    this.f31359v.f31624c.post(this.f31337O);
                    m12201m0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final HashSet m12186f() {
        Object c9022i;
        HashSet hashSet = new HashSet();
        Iterator it = this.f31340c.m12260d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C8997O) it.next()).f31424c.mContainer;
            if (viewGroup != null) {
                InterfaceC9017e0 factory = m12164L();
                C19981l.m26525g(factory, "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof AbstractC9015d0) {
                    c9022i = (AbstractC9015d0) tag;
                } else {
                    c9022i = new C9022i(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c9022i);
                }
                hashSet.add(c9022i);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m12187f0(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        ViewGroup viewGroupM12162J = m12162J(componentCallbacksC9028o);
        if (viewGroupM12162J == null || !(viewGroupM12162J instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM12162J).setDrawDisappearingViewsLast(!z10);
    }

    /* JADX INFO: renamed from: g */
    public final C8997O m12188g(ComponentCallbacksC9028o componentCallbacksC9028o) {
        String str = componentCallbacksC9028o.mWho;
        C8999Q c8999q = this.f31340c;
        C8997O c8997o = c8999q.f31436b.get(str);
        if (c8997o != null) {
            return c8997o;
        }
        C8997O c8997o2 = new C8997O(this.f31351n, c8999q, componentCallbacksC9028o);
        c8997o2.m12253j(this.f31359v.f31623b.getClassLoader());
        c8997o2.f31426e = this.f31358u;
        return c8997o2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: g0 */
    public final void m12189g0(String str, Bundle bundle) {
        o oVar = this.f31349l.get(str);
        if (oVar != null) {
            if (oVar.f31378a.mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
                oVar.mo831b(str, bundle);
            } else {
                this.f31348k.put(str, bundle);
            }
        } else {
            this.f31348k.put(str, bundle);
        }
        if (m12151M(2)) {
            Objects.toString(bundle);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12190h(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (m12151M(2)) {
            Objects.toString(componentCallbacksC9028o);
        }
        if (componentCallbacksC9028o.mDetached) {
            return;
        }
        componentCallbacksC9028o.mDetached = true;
        if (componentCallbacksC9028o.mAdded) {
            if (m12151M(2)) {
                componentCallbacksC9028o.toString();
            }
            C8999Q c8999q = this.f31340c;
            synchronized (c8999q.f31435a) {
                c8999q.f31435a.remove(componentCallbacksC9028o);
            }
            componentCallbacksC9028o.mAdded = false;
            if (m12152N(componentCallbacksC9028o)) {
                this.f31328F = true;
            }
            m12197k0(componentCallbacksC9028o);
        }
    }

    @SuppressLint({"SyntheticAccessor"})
    /* JADX INFO: renamed from: h0 */
    public final void m12191h0(String str, InterfaceC9131C interfaceC9131C, InterfaceC8995M interfaceC8995M) {
        AbstractC9187u lifecycle = interfaceC9131C.getLifecycle();
        if (lifecycle.mo12770b() == AbstractC9187u.b.DESTROYED) {
            return;
        }
        g gVar = new g(str, interfaceC8995M, lifecycle);
        o oVarPut = this.f31349l.put(str, new o(lifecycle, interfaceC8995M, gVar));
        if (oVarPut != null) {
            oVarPut.f31378a.mo12772d(oVarPut.f31380c);
        }
        if (m12151M(2)) {
            lifecycle.toString();
            Objects.toString(interfaceC8995M);
        }
        lifecycle.mo12769a(gVar);
    }

    /* JADX INFO: renamed from: i */
    public final void m12192i(boolean z10, Configuration configuration) {
        if (z10 && (this.f31359v instanceof InterfaceC20118b)) {
            m12199l0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null) {
                componentCallbacksC9028o.performConfigurationChanged(configuration);
                if (z10) {
                    componentCallbacksC9028o.mChildFragmentManager.m12192i(true, configuration);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m12193i0(ComponentCallbacksC9028o componentCallbacksC9028o, AbstractC9187u.b bVar) {
        if (componentCallbacksC9028o.equals(this.f31340c.m12258b(componentCallbacksC9028o.mWho)) && (componentCallbacksC9028o.mHost == null || componentCallbacksC9028o.mFragmentManager == this)) {
            componentCallbacksC9028o.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + componentCallbacksC9028o + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12194j(MenuItem menuItem) {
        if (this.f31358u < 1) {
            return false;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null && componentCallbacksC9028o.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m12195j0(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (componentCallbacksC9028o != null) {
            if (!componentCallbacksC9028o.equals(this.f31340c.m12258b(componentCallbacksC9028o.mWho)) || (componentCallbacksC9028o.mHost != null && componentCallbacksC9028o.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + componentCallbacksC9028o + " is not an active fragment of FragmentManager " + this);
            }
        }
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31362y;
        this.f31362y = componentCallbacksC9028o;
        m12206r(componentCallbacksC9028o2);
        m12206r(this.f31362y);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m12196k(Menu menu, MenuInflater menuInflater) {
        if (this.f31358u < 1) {
            return false;
        }
        ArrayList<ComponentCallbacksC9028o> arrayList = null;
        boolean z10 = false;
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null && componentCallbacksC9028o.isMenuVisible() && componentCallbacksC9028o.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(componentCallbacksC9028o);
                z10 = true;
            }
        }
        if (this.f31342e != null) {
            for (int i10 = 0; i10 < this.f31342e.size(); i10++) {
                ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31342e.get(i10);
                if (arrayList == null || !arrayList.contains(componentCallbacksC9028o2)) {
                    componentCallbacksC9028o2.onDestroyOptionsMenu();
                }
            }
        }
        this.f31342e = arrayList;
        return z10;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m12197k0(ComponentCallbacksC9028o componentCallbacksC9028o) {
        ViewGroup viewGroupM12162J = m12162J(componentCallbacksC9028o);
        if (viewGroupM12162J != null) {
            if (componentCallbacksC9028o.getPopExitAnim() + componentCallbacksC9028o.getPopEnterAnim() + componentCallbacksC9028o.getExitAnim() + componentCallbacksC9028o.getEnterAnim() > 0) {
                if (viewGroupM12162J.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupM12162J.setTag(R.id.visible_removing_fragment_view_tag, componentCallbacksC9028o);
                }
                ((ComponentCallbacksC9028o) viewGroupM12162J.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(componentCallbacksC9028o.getPopDirection());
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m12198l() {
        boolean zIsChangingConfigurations = true;
        this.f31331I = true;
        m12213y(true);
        Iterator it = m12186f().iterator();
        while (it.hasNext()) {
            ((AbstractC9015d0) it.next()).m12314e();
        }
        AbstractC9038y<?> abstractC9038y = this.f31359v;
        boolean z10 = abstractC9038y instanceof InterfaceC9169g0;
        C8999Q c8999q = this.f31340c;
        if (z10) {
            zIsChangingConfigurations = c8999q.f31438d.f31402e;
        } else {
            ActivityC9033t activityC9033t = abstractC9038y.f31623b;
            if (activityC9033t != null) {
                zIsChangingConfigurations = true ^ activityC9033t.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator<C9012c> it2 = this.f31347j.values().iterator();
            while (it2.hasNext()) {
                for (String str : it2.next().f31507a) {
                    C8992J c8992j = c8999q.f31438d;
                    c8992j.getClass();
                    m12151M(3);
                    c8992j.m12232b(str, false);
                }
            }
        }
        m12209u(-1);
        Object obj = this.f31359v;
        if (obj instanceof InterfaceC20119c) {
            ((InterfaceC20119c) obj).mo12344h(this.f31354q);
        }
        Object obj2 = this.f31359v;
        if (obj2 instanceof InterfaceC20118b) {
            ((InterfaceC20118b) obj2).mo12340a(this.f31353p);
        }
        Object obj3 = this.f31359v;
        if (obj3 instanceof InterfaceC19658r) {
            ((InterfaceC19658r) obj3).mo12350q(this.f31355r);
        }
        Object obj4 = this.f31359v;
        if (obj4 instanceof InterfaceC19659s) {
            ((InterfaceC19659s) obj4).mo12341d(this.f31356s);
        }
        Object obj5 = this.f31359v;
        if ((obj5 instanceof InterfaceC24886h) && this.f31361x == null) {
            ((InterfaceC24886h) obj5).mo11335n(this.f31357t);
        }
        this.f31359v = null;
        this.f31360w = null;
        this.f31361x = null;
        if (this.f31344g != null) {
            this.f31345h.m24229e();
            this.f31344g = null;
        }
        C18839h c18839h = this.f31324B;
        if (c18839h != null) {
            c18839h.m25086b();
            this.f31325C.m25086b();
            this.f31326D.m25086b();
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m12199l0(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new C9011b0());
        AbstractC9038y<?> abstractC9038y = this.f31359v;
        try {
            if (abstractC9038y != null) {
                abstractC9038y.mo12343g(printWriter, new String[0]);
            } else {
                m12210v("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m12200m(boolean z10) {
        if (z10 && (this.f31359v instanceof InterfaceC20119c)) {
            m12199l0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null) {
                componentCallbacksC9028o.performLowMemory();
                if (z10) {
                    componentCallbacksC9028o.mChildFragmentManager.m12200m(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m12201m0() {
        synchronized (this.f31338a) {
            try {
                if (this.f31338a.isEmpty()) {
                    this.f31345h.m24230f(m12160H() > 0 && m12153P(this.f31361x));
                } else {
                    this.f31345h.m24230f(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m12202n(boolean z10, boolean z11) {
        if (z11 && (this.f31359v instanceof InterfaceC19658r)) {
            m12199l0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null) {
                componentCallbacksC9028o.performMultiWindowModeChanged(z10);
                if (z11) {
                    componentCallbacksC9028o.mChildFragmentManager.m12202n(z10, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m12203o() {
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12261e()) {
            if (componentCallbacksC9028o != null) {
                componentCallbacksC9028o.onHiddenChanged(componentCallbacksC9028o.isHidden());
                componentCallbacksC9028o.mChildFragmentManager.m12203o();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m12204p(MenuItem menuItem) {
        if (this.f31358u < 1) {
            return false;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null && componentCallbacksC9028o.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final void m12205q(Menu menu) {
        if (this.f31358u < 1) {
            return;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null) {
                componentCallbacksC9028o.performOptionsMenuClosed(menu);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m12206r(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (componentCallbacksC9028o != null) {
            if (componentCallbacksC9028o.equals(this.f31340c.m12258b(componentCallbacksC9028o.mWho))) {
                componentCallbacksC9028o.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m12207s(boolean z10, boolean z11) {
        if (z11 && (this.f31359v instanceof InterfaceC19659s)) {
            m12199l0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null) {
                componentCallbacksC9028o.performPictureInPictureModeChanged(z10);
                if (z11) {
                    componentCallbacksC9028o.mChildFragmentManager.m12207s(z10, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m12208t(Menu menu) {
        boolean z10 = false;
        if (this.f31358u < 1) {
            return false;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o : this.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null && componentCallbacksC9028o.isMenuVisible() && componentCallbacksC9028o.performPrepareOptionsMenu(menu)) {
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
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31361x;
        if (componentCallbacksC9028o != null) {
            sb2.append(componentCallbacksC9028o.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f31361x)));
            sb2.append("}");
        } else {
            AbstractC9038y<?> abstractC9038y = this.f31359v;
            if (abstractC9038y != null) {
                sb2.append(abstractC9038y.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f31359v)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m12209u(int i10) {
        try {
            this.f31339b = true;
            for (C8997O c8997o : this.f31340c.f31436b.values()) {
                if (c8997o != null) {
                    c8997o.f31426e = i10;
                }
            }
            m12167R(i10, false);
            Iterator it = m12186f().iterator();
            while (it.hasNext()) {
                ((AbstractC9015d0) it.next()).m12314e();
            }
            this.f31339b = false;
            m12213y(true);
        } catch (Throwable th2) {
            this.f31339b = false;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m12210v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strM10d = C0002c.m10d(str, "    ");
        C8999Q c8999q = this.f31340c;
        c8999q.getClass();
        String str2 = str + "    ";
        HashMap<String, C8997O> map = c8999q.f31436b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C8997O c8997o : map.values()) {
                printWriter.print(str);
                if (c8997o != null) {
                    ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
                    printWriter.println(componentCallbacksC9028o);
                    componentCallbacksC9028o.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList<ComponentCallbacksC9028o> arrayList = c8999q.f31435a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size3; i10++) {
                ComponentCallbacksC9028o componentCallbacksC9028o2 = arrayList.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC9028o2.toString());
            }
        }
        ArrayList<ComponentCallbacksC9028o> arrayList2 = this.f31342e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i11 = 0; i11 < size2; i11++) {
                ComponentCallbacksC9028o componentCallbacksC9028o3 = this.f31342e.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC9028o3.toString());
            }
        }
        ArrayList<C9008a> arrayList3 = this.f31341d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i12 = 0; i12 < size; i12++) {
                C9008a c9008a = this.f31341d.get(i12);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i12);
                printWriter.print(": ");
                printWriter.println(c9008a.toString());
                c9008a.m12300k(strM10d, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f31346i.get());
        synchronized (this.f31338a) {
            try {
                int size4 = this.f31338a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i13 = 0; i13 < size4; i13++) {
                        Object obj = (q) this.f31338a.get(i13);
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
        printWriter.println(this.f31359v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f31360w);
        if (this.f31361x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f31361x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f31358u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f31329G);
        printWriter.print(" mStopped=");
        printWriter.print(this.f31330H);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f31331I);
        if (this.f31328F) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f31328F);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m12211w(q qVar, boolean z10) {
        if (!z10) {
            if (this.f31359v == null) {
                if (!this.f31331I) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (m12166Q()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f31338a) {
            try {
                if (this.f31359v == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f31338a.add(qVar);
                    m12185e0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m12212x(boolean z10) {
        if (this.f31339b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f31359v == null) {
            if (!this.f31331I) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f31359v.f31624c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10 && m12166Q()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f31333K == null) {
            this.f31333K = new ArrayList<>();
            this.f31334L = new ArrayList<>();
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m12213y(boolean z10) {
        boolean zMo12230a;
        m12212x(z10);
        boolean z11 = false;
        while (true) {
            ArrayList<C9008a> arrayList = this.f31333K;
            ArrayList<Boolean> arrayList2 = this.f31334L;
            synchronized (this.f31338a) {
                if (this.f31338a.isEmpty()) {
                    zMo12230a = false;
                } else {
                    try {
                        int size = this.f31338a.size();
                        zMo12230a = false;
                        for (int i10 = 0; i10 < size; i10++) {
                            zMo12230a |= this.f31338a.get(i10).mo12230a(arrayList, arrayList2);
                        }
                        this.f31338a.clear();
                        this.f31359v.f31624c.removeCallbacks(this.f31337O);
                    } catch (Throwable th2) {
                        this.f31338a.clear();
                        this.f31359v.f31624c.removeCallbacks(this.f31337O);
                        throw th2;
                    }
                }
            }
            if (!zMo12230a) {
                break;
            }
            this.f31339b = true;
            try {
                m12177a0(this.f31333K, this.f31334L);
                m12184e();
                z11 = true;
            } catch (Throwable th3) {
                m12184e();
                throw th3;
            }
        }
        m12201m0();
        if (this.f31332J) {
            this.f31332J = false;
            for (C8997O c8997o : this.f31340c.m12260d()) {
                ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
                if (componentCallbacksC9028o.mDeferStart) {
                    if (this.f31339b) {
                        this.f31332J = true;
                    } else {
                        componentCallbacksC9028o.mDeferStart = false;
                        c8997o.m12252i();
                    }
                }
            }
        }
        this.f31340c.f31436b.values().removeAll(Collections.singleton(null));
        return z11;
    }

    /* JADX INFO: renamed from: z */
    public final void m12214z(C9008a c9008a, boolean z10) {
        if (z10 && (this.f31359v == null || this.f31331I)) {
            return;
        }
        m12212x(z10);
        c9008a.mo12230a(this.f31333K, this.f31334L);
        this.f31339b = true;
        try {
            m12177a0(this.f31333K, this.f31334L);
            m12184e();
            m12201m0();
            boolean z11 = this.f31332J;
            C8999Q c8999q = this.f31340c;
            if (z11) {
                this.f31332J = false;
                for (C8997O c8997o : c8999q.m12260d()) {
                    ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
                    if (componentCallbacksC9028o.mDeferStart) {
                        if (this.f31339b) {
                            this.f31332J = true;
                        } else {
                            componentCallbacksC9028o.mDeferStart = false;
                            c8997o.m12252i();
                        }
                    }
                }
            }
            c8999q.f31436b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th2) {
            m12184e();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$m */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class m {
        @Deprecated
        /* JADX INFO: renamed from: a */
        public void mo12222a(ComponentCallbacksC9028o componentCallbacksC9028o) {
        }

        /* JADX INFO: renamed from: b */
        public void mo12223b(ComponentCallbacksC9028o componentCallbacksC9028o) {
        }

        /* JADX INFO: renamed from: c */
        public void mo12224c(ComponentCallbacksC9028o componentCallbacksC9028o) {
        }

        /* JADX INFO: renamed from: e */
        public void mo7031e(ComponentCallbacksC9028o componentCallbacksC9028o) {
        }

        /* JADX INFO: renamed from: f */
        public void mo12226f(ComponentCallbacksC9028o componentCallbacksC9028o) {
        }

        /* JADX INFO: renamed from: h */
        public void mo12227h(ComponentCallbacksC9028o componentCallbacksC9028o) {
        }

        /* JADX INFO: renamed from: d */
        public void mo12225d(ComponentCallbacksC9028o componentCallbacksC9028o, Bundle bundle) {
        }

        /* JADX INFO: renamed from: g */
        public void mo214g(AbstractC8989G abstractC8989G, ComponentCallbacksC9028o componentCallbacksC9028o, View view, Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$p */
    /* JADX INFO: compiled from: MusicApp */
    public interface p {
        /* JADX INFO: renamed from: c */
        void mo5665c();

        /* JADX INFO: renamed from: a */
        default void mo12228a(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        }

        /* JADX INFO: renamed from: b */
        default void mo12229b(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        }
    }
}
