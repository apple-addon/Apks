package androidx.fragment.app;

import androidx.lifecycle.AbstractC9187u;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;
import p118F9.C1365k;
import p460W2.C7386b;

/* JADX INFO: renamed from: androidx.fragment.app.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9008a extends AbstractC9000S implements AbstractC8989G.k, AbstractC8989G.q {

    /* JADX INFO: renamed from: r */
    public final AbstractC8989G f31488r;

    /* JADX INFO: renamed from: s */
    public boolean f31489s;

    /* JADX INFO: renamed from: t */
    public int f31490t;

    /* JADX INFO: renamed from: u */
    public boolean f31491u;

    public C9008a(AbstractC8989G abstractC8989G) {
        abstractC8989G.m12163K();
        AbstractC9038y<?> abstractC9038y = abstractC8989G.f31359v;
        if (abstractC9038y != null) {
            abstractC9038y.f31623b.getClassLoader();
        }
        this.f31490t = -1;
        this.f31491u = false;
        this.f31488r = abstractC8989G;
    }

    @Override // androidx.fragment.app.AbstractC8989G.q
    /* JADX INFO: renamed from: a */
    public final boolean mo12230a(ArrayList<C9008a> arrayList, ArrayList<Boolean> arrayList2) {
        if (AbstractC8989G.m12151M(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f31445g) {
            return true;
        }
        AbstractC8989G abstractC8989G = this.f31488r;
        if (abstractC8989G.f31341d == null) {
            abstractC8989G.f31341d = new ArrayList<>();
        }
        abstractC8989G.f31341d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.AbstractC9000S
    /* JADX INFO: renamed from: d */
    public final void mo12268d(int i10, ComponentCallbacksC9028o componentCallbacksC9028o, String str, int i11) {
        String str2 = componentCallbacksC9028o.mPreviousWho;
        if (str2 != null) {
            C7386b.m9835c(componentCallbacksC9028o, str2);
        }
        Class<?> cls = componentCallbacksC9028o.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = componentCallbacksC9028o.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(componentCallbacksC9028o);
                sb2.append(": was ");
                throw new IllegalStateException(C1365k.m2299c(sb2, componentCallbacksC9028o.mTag, " now ", str));
            }
            componentCallbacksC9028o.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + componentCallbacksC9028o + " with tag " + str + " to container view with no id");
            }
            int i12 = componentCallbacksC9028o.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + componentCallbacksC9028o + ": was " + componentCallbacksC9028o.mFragmentId + " now " + i10);
            }
            componentCallbacksC9028o.mFragmentId = i10;
            componentCallbacksC9028o.mContainerId = i10;
        }
        m12266b(new AbstractC9000S.a(componentCallbacksC9028o, i11));
        componentCallbacksC9028o.mFragmentManager = this.f31488r;
    }

    /* JADX INFO: renamed from: g */
    public final void m12296g(int i10) {
        if (this.f31445g) {
            if (AbstractC8989G.m12151M(2)) {
                toString();
            }
            ArrayList<AbstractC9000S.a> arrayList = this.f31439a;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC9000S.a aVar = arrayList.get(i11);
                ComponentCallbacksC9028o componentCallbacksC9028o = aVar.f31457b;
                if (componentCallbacksC9028o != null) {
                    componentCallbacksC9028o.mBackStackNesting += i10;
                    if (AbstractC8989G.m12151M(2)) {
                        Objects.toString(aVar.f31457b);
                        int i12 = aVar.f31457b.mBackStackNesting;
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC8989G.k
    public final int getId() {
        return this.f31490t;
    }

    @Override // androidx.fragment.app.AbstractC8989G.k
    public final String getName() {
        return this.f31447i;
    }

    /* JADX INFO: renamed from: h */
    public final int m12297h(boolean z10) {
        if (this.f31489s) {
            throw new IllegalStateException("commit already called");
        }
        if (AbstractC8989G.m12151M(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new C9011b0());
            m12300k("  ", printWriter, true);
            printWriter.close();
        }
        this.f31489s = true;
        boolean z11 = this.f31445g;
        AbstractC8989G abstractC8989G = this.f31488r;
        if (z11) {
            this.f31490t = abstractC8989G.f31346i.getAndIncrement();
        } else {
            this.f31490t = -1;
        }
        abstractC8989G.m12211w(this, z10);
        return this.f31490t;
    }

    /* JADX INFO: renamed from: i */
    public final void m12298i() {
        if (this.f31445g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f31446h = false;
        this.f31488r.m12214z(this, false);
    }

    /* JADX INFO: renamed from: j */
    public final void m12299j() {
        if (this.f31445g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f31446h = false;
        this.f31488r.m12214z(this, true);
    }

    /* JADX INFO: renamed from: k */
    public final void m12300k(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f31447i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f31490t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f31489s);
            if (this.f31444f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f31444f));
            }
            if (this.f31440b != 0 || this.f31441c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f31440b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f31441c));
            }
            if (this.f31442d != 0 || this.f31443e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f31442d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f31443e));
            }
            if (this.f31448j != 0 || this.f31449k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f31448j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f31449k);
            }
            if (this.f31450l != 0 || this.f31451m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f31450l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f31451m);
            }
        }
        ArrayList<AbstractC9000S.a> arrayList = this.f31439a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC9000S.a aVar = arrayList.get(i10);
            switch (aVar.f31456a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f31456a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f31457b);
            if (z10) {
                if (aVar.f31459d != 0 || aVar.f31460e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f31459d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f31460e));
                }
                if (aVar.f31461f != 0 || aVar.f31462g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f31461f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f31462g));
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final C9008a m12301l(ComponentCallbacksC9028o componentCallbacksC9028o) {
        AbstractC8989G abstractC8989G = componentCallbacksC9028o.mFragmentManager;
        if (abstractC8989G == null || abstractC8989G == this.f31488r) {
            m12266b(new AbstractC9000S.a(componentCallbacksC9028o, 4));
            return this;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC9028o.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: renamed from: m */
    public final C9008a m12302m(ComponentCallbacksC9028o componentCallbacksC9028o) {
        AbstractC8989G abstractC8989G = componentCallbacksC9028o.mFragmentManager;
        if (abstractC8989G == null || abstractC8989G == this.f31488r) {
            m12266b(new AbstractC9000S.a(componentCallbacksC9028o, 3));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC9028o.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: renamed from: n */
    public final C9008a m12303n(ComponentCallbacksC9028o componentCallbacksC9028o, AbstractC9187u.b bVar) {
        AbstractC8989G abstractC8989G = componentCallbacksC9028o.mFragmentManager;
        AbstractC8989G abstractC8989G2 = this.f31488r;
        if (abstractC8989G != abstractC8989G2) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + abstractC8989G2);
        }
        if (bVar == AbstractC9187u.b.INITIALIZED && componentCallbacksC9028o.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        }
        if (bVar == AbstractC9187u.b.DESTROYED) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
        AbstractC9000S.a aVar = new AbstractC9000S.a();
        aVar.f31456a = 10;
        aVar.f31457b = componentCallbacksC9028o;
        aVar.f31458c = false;
        aVar.f31463h = componentCallbacksC9028o.mMaxState;
        aVar.f31464i = bVar;
        m12266b(aVar);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final C9008a m12304o(ComponentCallbacksC9028o componentCallbacksC9028o) {
        AbstractC8989G abstractC8989G;
        if (componentCallbacksC9028o == null || (abstractC8989G = componentCallbacksC9028o.mFragmentManager) == null || abstractC8989G == this.f31488r) {
            m12266b(new AbstractC9000S.a(componentCallbacksC9028o, 8));
            return this;
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC9028o.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: renamed from: p */
    public final C9008a m12305p(ComponentCallbacksC9028o componentCallbacksC9028o) {
        AbstractC8989G abstractC8989G = componentCallbacksC9028o.mFragmentManager;
        if (abstractC8989G == null || abstractC8989G == this.f31488r) {
            m12266b(new AbstractC9000S.a(componentCallbacksC9028o, 5));
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC9028o.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f31490t >= 0) {
            sb2.append(" #");
            sb2.append(this.f31490t);
        }
        if (this.f31447i != null) {
            sb2.append(" ");
            sb2.append(this.f31447i);
        }
        sb2.append("}");
        return sb2.toString();
    }

    public C9008a(C9008a c9008a) {
        c9008a.f31488r.m12163K();
        AbstractC9038y<?> abstractC9038y = c9008a.f31488r.f31359v;
        if (abstractC9038y != null) {
            abstractC9038y.f31623b.getClassLoader();
        }
        for (AbstractC9000S.a aVar : c9008a.f31439a) {
            ArrayList<AbstractC9000S.a> arrayList = this.f31439a;
            AbstractC9000S.a aVar2 = new AbstractC9000S.a();
            aVar2.f31456a = aVar.f31456a;
            aVar2.f31457b = aVar.f31457b;
            aVar2.f31458c = aVar.f31458c;
            aVar2.f31459d = aVar.f31459d;
            aVar2.f31460e = aVar.f31460e;
            aVar2.f31461f = aVar.f31461f;
            aVar2.f31462g = aVar.f31462g;
            aVar2.f31463h = aVar.f31463h;
            aVar2.f31464i = aVar.f31464i;
            arrayList.add(aVar2);
        }
        this.f31440b = c9008a.f31440b;
        this.f31441c = c9008a.f31441c;
        this.f31442d = c9008a.f31442d;
        this.f31443e = c9008a.f31443e;
        this.f31444f = c9008a.f31444f;
        this.f31445g = c9008a.f31445g;
        this.f31446h = c9008a.f31446h;
        this.f31447i = c9008a.f31447i;
        this.f31450l = c9008a.f31450l;
        this.f31451m = c9008a.f31451m;
        this.f31448j = c9008a.f31448j;
        this.f31449k = c9008a.f31449k;
        if (c9008a.f31452n != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f31452n = arrayList2;
            arrayList2.addAll(c9008a.f31452n);
        }
        if (c9008a.f31453o != null) {
            ArrayList<String> arrayList3 = new ArrayList<>();
            this.f31453o = arrayList3;
            arrayList3.addAll(c9008a.f31453o);
        }
        this.f31454p = c9008a.f31454p;
        this.f31490t = -1;
        this.f31491u = false;
        this.f31488r = c9008a.f31488r;
        this.f31489s = c9008a.f31489s;
        this.f31490t = c9008a.f31490t;
        this.f31491u = c9008a.f31491u;
    }
}
