package androidx.fragment.app;

import androidx.lifecycle.AbstractC2922u;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2853a extends S implements G.k, G.q {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final G f31027r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f31028s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f31029t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f31030u;

    public C2853a(G g10) {
        g10.K();
        AbstractC2876y<?> abstractC2876y = g10.f30901v;
        if (abstractC2876y != null) {
            abstractC2876y.f31160b.getClassLoader();
        }
        this.f31029t = -1;
        this.f31030u = false;
        this.f31027r = g10;
    }

    @Override // androidx.fragment.app.G.q
    public final boolean a(ArrayList<C2853a> arrayList, ArrayList<Boolean> arrayList2) {
        if (G.M(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f30985g) {
            return true;
        }
        G g10 = this.f31027r;
        if (g10.f30884d == null) {
            g10.f30884d = new ArrayList<>();
        }
        g10.f30884d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.S
    public final void d(int i10, ComponentCallbacksC2867o componentCallbacksC2867o, String str, int i11) {
        String str2 = componentCallbacksC2867o.mPreviousWho;
        if (str2 != null) {
            W2.b.c(componentCallbacksC2867o, str2);
        }
        Class<?> cls = componentCallbacksC2867o.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = componentCallbacksC2867o.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(componentCallbacksC2867o);
                sb2.append(": was ");
                throw new IllegalStateException(F9.k.c(sb2, componentCallbacksC2867o.mTag, " now ", str));
            }
            componentCallbacksC2867o.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + componentCallbacksC2867o + " with tag " + str + " to container view with no id");
            }
            int i12 = componentCallbacksC2867o.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + componentCallbacksC2867o + ": was " + componentCallbacksC2867o.mFragmentId + " now " + i10);
            }
            componentCallbacksC2867o.mFragmentId = i10;
            componentCallbacksC2867o.mContainerId = i10;
        }
        b(new S.a(componentCallbacksC2867o, i11));
        componentCallbacksC2867o.mFragmentManager = this.f31027r;
    }

    public final void g(int i10) {
        if (this.f30985g) {
            if (G.M(2)) {
                toString();
            }
            ArrayList<S.a> arrayList = this.f30979a;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                S.a aVar = arrayList.get(i11);
                ComponentCallbacksC2867o componentCallbacksC2867o = aVar.f30996b;
                if (componentCallbacksC2867o != null) {
                    componentCallbacksC2867o.mBackStackNesting += i10;
                    if (G.M(2)) {
                        Objects.toString(aVar.f30996b);
                        int i12 = aVar.f30996b.mBackStackNesting;
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.G.k
    public final int getId() {
        return this.f31029t;
    }

    @Override // androidx.fragment.app.G.k
    public final String getName() {
        return this.f30987i;
    }

    public final int h(boolean z10) {
        if (this.f31028s) {
            throw new IllegalStateException("commit already called");
        }
        if (G.M(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new b0());
            k("  ", printWriter, true);
            printWriter.close();
        }
        this.f31028s = true;
        boolean z11 = this.f30985g;
        G g10 = this.f31027r;
        if (z11) {
            this.f31029t = g10.f30889i.getAndIncrement();
        } else {
            this.f31029t = -1;
        }
        g10.w(this, z10);
        return this.f31029t;
    }

    public final void i() {
        if (this.f30985g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f30986h = false;
        this.f31027r.z(this, false);
    }

    public final void j() {
        if (this.f30985g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f30986h = false;
        this.f31027r.z(this, true);
    }

    public final void k(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f30987i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f31029t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f31028s);
            if (this.f30984f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f30984f));
            }
            if (this.f30980b != 0 || this.f30981c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f30980b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f30981c));
            }
            if (this.f30982d != 0 || this.f30983e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f30982d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f30983e));
            }
            if (this.f30988j != 0 || this.f30989k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f30988j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f30989k);
            }
            if (this.l != 0 || this.f30990m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f30990m);
            }
        }
        ArrayList<S.a> arrayList = this.f30979a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            S.a aVar = arrayList.get(i10);
            switch (aVar.f30995a) {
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
                    str2 = "cmd=" + aVar.f30995a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f30996b);
            if (z10) {
                if (aVar.f30998d != 0 || aVar.f30999e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f30998d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f30999e));
                }
                if (aVar.f31000f != 0 || aVar.f31001g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f31000f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f31001g));
                }
            }
        }
    }

    public final C2853a l(ComponentCallbacksC2867o componentCallbacksC2867o) {
        G g10 = componentCallbacksC2867o.mFragmentManager;
        if (g10 == null || g10 == this.f31027r) {
            b(new S.a(componentCallbacksC2867o, 4));
            return this;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC2867o.toString() + " is already attached to a FragmentManager.");
    }

    public final C2853a m(ComponentCallbacksC2867o componentCallbacksC2867o) {
        G g10 = componentCallbacksC2867o.mFragmentManager;
        if (g10 == null || g10 == this.f31027r) {
            b(new S.a(componentCallbacksC2867o, 3));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC2867o.toString() + " is already attached to a FragmentManager.");
    }

    public final C2853a n(ComponentCallbacksC2867o componentCallbacksC2867o, AbstractC2922u.b bVar) {
        G g10 = componentCallbacksC2867o.mFragmentManager;
        G g11 = this.f31027r;
        if (g10 != g11) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + g11);
        }
        if (bVar == AbstractC2922u.b.INITIALIZED && componentCallbacksC2867o.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        }
        if (bVar == AbstractC2922u.b.DESTROYED) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
        S.a aVar = new S.a();
        aVar.f30995a = 10;
        aVar.f30996b = componentCallbacksC2867o;
        aVar.f30997c = false;
        aVar.f31002h = componentCallbacksC2867o.mMaxState;
        aVar.f31003i = bVar;
        b(aVar);
        return this;
    }

    public final C2853a o(ComponentCallbacksC2867o componentCallbacksC2867o) {
        G g10;
        if (componentCallbacksC2867o == null || (g10 = componentCallbacksC2867o.mFragmentManager) == null || g10 == this.f31027r) {
            b(new S.a(componentCallbacksC2867o, 8));
            return this;
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC2867o.toString() + " is already attached to a FragmentManager.");
    }

    public final C2853a p(ComponentCallbacksC2867o componentCallbacksC2867o) {
        G g10 = componentCallbacksC2867o.mFragmentManager;
        if (g10 == null || g10 == this.f31027r) {
            b(new S.a(componentCallbacksC2867o, 5));
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC2867o.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f31029t >= 0) {
            sb2.append(" #");
            sb2.append(this.f31029t);
        }
        if (this.f30987i != null) {
            sb2.append(" ");
            sb2.append(this.f30987i);
        }
        sb2.append("}");
        return sb2.toString();
    }

    public C2853a(C2853a c2853a) {
        c2853a.f31027r.K();
        AbstractC2876y<?> abstractC2876y = c2853a.f31027r.f30901v;
        if (abstractC2876y != null) {
            abstractC2876y.f31160b.getClassLoader();
        }
        for (S.a aVar : c2853a.f30979a) {
            ArrayList<S.a> arrayList = this.f30979a;
            S.a aVar2 = new S.a();
            aVar2.f30995a = aVar.f30995a;
            aVar2.f30996b = aVar.f30996b;
            aVar2.f30997c = aVar.f30997c;
            aVar2.f30998d = aVar.f30998d;
            aVar2.f30999e = aVar.f30999e;
            aVar2.f31000f = aVar.f31000f;
            aVar2.f31001g = aVar.f31001g;
            aVar2.f31002h = aVar.f31002h;
            aVar2.f31003i = aVar.f31003i;
            arrayList.add(aVar2);
        }
        this.f30980b = c2853a.f30980b;
        this.f30981c = c2853a.f30981c;
        this.f30982d = c2853a.f30982d;
        this.f30983e = c2853a.f30983e;
        this.f30984f = c2853a.f30984f;
        this.f30985g = c2853a.f30985g;
        this.f30986h = c2853a.f30986h;
        this.f30987i = c2853a.f30987i;
        this.l = c2853a.l;
        this.f30990m = c2853a.f30990m;
        this.f30988j = c2853a.f30988j;
        this.f30989k = c2853a.f30989k;
        if (c2853a.f30991n != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f30991n = arrayList2;
            arrayList2.addAll(c2853a.f30991n);
        }
        if (c2853a.f30992o != null) {
            ArrayList<String> arrayList3 = new ArrayList<>();
            this.f30992o = arrayList3;
            arrayList3.addAll(c2853a.f30992o);
        }
        this.f30993p = c2853a.f30993p;
        this.f31029t = -1;
        this.f31030u = false;
        this.f31027r = c2853a.f31027r;
        this.f31028s = c2853a.f31028s;
        this.f31029t = c2853a.f31029t;
        this.f31030u = c2853a.f31030u;
    }
}
