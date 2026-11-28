package androidx.fragment.app;

import H.C1151a;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f31052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f31053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f31054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31056e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final O f31057h;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(b.EnumC0356b finalState, b.a lifecycleImpact, O o10, p352r2.d dVar) {
            kotlin.jvm.internal.l.g(finalState, "finalState");
            kotlin.jvm.internal.l.g(lifecycleImpact, "lifecycleImpact");
            ComponentCallbacksC2867o componentCallbacksC2867o = o10.f30964c;
            kotlin.jvm.internal.l.f(componentCallbacksC2867o, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, componentCallbacksC2867o, dVar);
            this.f31057h = o10;
        }

        @Override // androidx.fragment.app.d0.b
        public final void b() {
            super.b();
            this.f31057h.i();
        }

        @Override // androidx.fragment.app.d0.b
        public final void d() {
            b.a aVar = this.f31059b;
            b.a aVar2 = b.a.ADDING;
            O o10 = this.f31057h;
            if (aVar != aVar2) {
                if (aVar == b.a.REMOVING) {
                    ComponentCallbacksC2867o componentCallbacksC2867o = o10.f30964c;
                    kotlin.jvm.internal.l.f(componentCallbacksC2867o, "fragmentStateManager.fragment");
                    View viewRequireView = componentCallbacksC2867o.requireView();
                    kotlin.jvm.internal.l.f(viewRequireView, "fragment.requireView()");
                    if (G.M(2)) {
                        Objects.toString(viewRequireView.findFocus());
                        viewRequireView.toString();
                        componentCallbacksC2867o.toString();
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            ComponentCallbacksC2867o componentCallbacksC2867o2 = o10.f30964c;
            kotlin.jvm.internal.l.f(componentCallbacksC2867o2, "fragmentStateManager.fragment");
            View viewFindFocus = componentCallbacksC2867o2.mView.findFocus();
            if (viewFindFocus != null) {
                componentCallbacksC2867o2.setFocusedView(viewFindFocus);
                if (G.M(2)) {
                    viewFindFocus.toString();
                    componentCallbacksC2867o2.toString();
                }
            }
            View viewRequireView2 = this.f31060c.requireView();
            kotlin.jvm.internal.l.f(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                o10.a();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(componentCallbacksC2867o2.getPostOnViewCreatedAlpha());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31067a;

        static {
            int[] iArr = new int[b.a.values().length];
            try {
                iArr[b.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f31067a = iArr;
        }
    }

    public d0(ViewGroup container) {
        kotlin.jvm.internal.l.g(container, "container");
        this.f31052a = container;
        this.f31053b = new ArrayList();
        this.f31054c = new ArrayList();
    }

    public static final d0 f(ViewGroup container, G fragmentManager) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(fragmentManager, "fragmentManager");
        kotlin.jvm.internal.l.f(fragmentManager.L(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof d0) {
            return (d0) tag;
        }
        C2861i c2861i = new C2861i(container);
        container.setTag(R.id.special_effects_controller_view_tag, c2861i);
        return c2861i;
    }

    public final void a(b.EnumC0356b enumC0356b, b.a aVar, O o10) {
        synchronized (this.f31053b) {
            p352r2.d dVar = new p352r2.d();
            ComponentCallbacksC2867o componentCallbacksC2867o = o10.f30964c;
            kotlin.jvm.internal.l.f(componentCallbacksC2867o, "fragmentStateManager.fragment");
            b bVarD = d(componentCallbacksC2867o);
            if (bVarD != null) {
                bVarD.c(enumC0356b, aVar);
                return;
            }
            final a aVar2 = new a(enumC0356b, aVar, o10, dVar);
            this.f31053b.add(aVar2);
            aVar2.f31061d.add(new Runnable() { // from class: androidx.fragment.app.c0
                @Override // java.lang.Runnable
                public final void run() {
                    d0 this$0 = this.f31047a;
                    kotlin.jvm.internal.l.g(this$0, "this$0");
                    d0.a aVar3 = aVar2;
                    if (this$0.f31053b.contains(aVar3)) {
                        d0.b.EnumC0356b enumC0356b2 = aVar3.f31058a;
                        View view = aVar3.f31060c.mView;
                        kotlin.jvm.internal.l.f(view, "operation.fragment.mView");
                        enumC0356b2.a(view);
                    }
                }
            });
            aVar2.f31061d.add(new C3.X(this, 2, aVar2));
            Unit unit = Unit.f62964a;
        }
    }

    public abstract void b(ArrayList arrayList, boolean z10);

    public final void c() {
        if (this.f31056e) {
            return;
        }
        ViewGroup viewGroup = this.f31052a;
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.f31055d = false;
            return;
        }
        synchronized (this.f31053b) {
            try {
                if (!this.f31053b.isEmpty()) {
                    ArrayList<b> arrayListO0 = p042bi.v.O0(this.f31054c);
                    this.f31054c.clear();
                    for (b bVar : arrayListO0) {
                        if (G.M(2)) {
                            Objects.toString(bVar);
                        }
                        bVar.a();
                        if (!bVar.f31064g) {
                            this.f31054c.add(bVar);
                        }
                    }
                    h();
                    ArrayList arrayListO1 = p042bi.v.O0(this.f31053b);
                    this.f31053b.clear();
                    this.f31054c.addAll(arrayListO1);
                    G.M(2);
                    Iterator it = arrayListO1.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).d();
                    }
                    b(arrayListO1, this.f31055d);
                    this.f31055d = false;
                    G.M(2);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final b d(ComponentCallbacksC2867o componentCallbacksC2867o) {
        Object next;
        Iterator it = this.f31053b.iterator();
        while (it.hasNext()) {
            next = it.next();
            b bVar = (b) next;
            if (kotlin.jvm.internal.l.c(bVar.f31060c, componentCallbacksC2867o) && !bVar.f31063f) {
                return (b) next;
            }
        }
        next = null;
        return (b) next;
    }

    public final void e() {
        G.M(2);
        ViewGroup viewGroup = this.f31052a;
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f31053b) {
            try {
                h();
                Iterator it = this.f31053b.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).d();
                }
                for (b bVar : p042bi.v.O0(this.f31054c)) {
                    if (G.M(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.f31052a);
                        }
                        Objects.toString(bVar);
                    }
                    bVar.a();
                }
                for (b bVar2 : p042bi.v.O0(this.f31053b)) {
                    if (G.M(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.f31052a);
                        }
                        Objects.toString(bVar2);
                    }
                    bVar2.a();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g() {
        Object objPrevious;
        synchronized (this.f31053b) {
            try {
                h();
                ArrayList arrayList = this.f31053b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    b bVar = (b) objPrevious;
                    b.EnumC0356b.a aVar = b.EnumC0356b.Companion;
                    View view = bVar.f31060c.mView;
                    kotlin.jvm.internal.l.f(view, "operation.fragment.mView");
                    aVar.getClass();
                    b.EnumC0356b enumC0356bA = b.EnumC0356b.a.a(view);
                    b.EnumC0356b enumC0356b = bVar.f31058a;
                    b.EnumC0356b enumC0356b2 = b.EnumC0356b.VISIBLE;
                    if (enumC0356b == enumC0356b2 && enumC0356bA != enumC0356b2) {
                        break;
                    }
                }
                b bVar2 = (b) objPrevious;
                ComponentCallbacksC2867o componentCallbacksC2867o = bVar2 != null ? bVar2.f31060c : null;
                this.f31056e = componentCallbacksC2867o != null ? componentCallbacksC2867o.isPostponed() : false;
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h() {
        for (b bVar : this.f31053b) {
            if (bVar.f31059b == b.a.ADDING) {
                View viewRequireView = bVar.f31060c.requireView();
                kotlin.jvm.internal.l.f(viewRequireView, "fragment.requireView()");
                b.EnumC0356b.a aVar = b.EnumC0356b.Companion;
                int visibility = viewRequireView.getVisibility();
                aVar.getClass();
                bVar.c(b.EnumC0356b.a.b(visibility), b.a.NONE);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public EnumC0356b f31058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f31059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ComponentCallbacksC2867o f31060c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f31061d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final LinkedHashSet f31062e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f31063f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f31064g;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            private static final /* synthetic */ a[] $VALUES;
            public static final a ADDING;
            public static final a NONE;
            public static final a REMOVING;

            static {
                a aVar = new a("NONE", 0);
                NONE = aVar;
                a aVar2 = new a("ADDING", 1);
                ADDING = aVar2;
                a aVar3 = new a("REMOVING", 2);
                REMOVING = aVar3;
                $VALUES = new a[]{aVar, aVar2, aVar3};
            }

            public a() {
                throw null;
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: androidx.fragment.app.d0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC0356b {
            private static final /* synthetic */ EnumC0356b[] $VALUES;
            public static final a Companion;
            public static final EnumC0356b GONE;
            public static final EnumC0356b INVISIBLE;
            public static final EnumC0356b REMOVED;
            public static final EnumC0356b VISIBLE;

            /* JADX INFO: renamed from: androidx.fragment.app.d0$b$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a {
                public static EnumC0356b a(View view) {
                    kotlin.jvm.internal.l.g(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? EnumC0356b.INVISIBLE : b(view.getVisibility());
                }

                public static EnumC0356b b(int i10) {
                    if (i10 == 0) {
                        return EnumC0356b.VISIBLE;
                    }
                    if (i10 == 4) {
                        return EnumC0356b.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return EnumC0356b.GONE;
                    }
                    throw new IllegalArgumentException(F9.c.a(i10, "Unknown visibility "));
                }
            }

            /* JADX INFO: renamed from: androidx.fragment.app.d0$b$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0357b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f31065a;

                static {
                    int[] iArr = new int[EnumC0356b.values().length];
                    try {
                        iArr[EnumC0356b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC0356b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC0356b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[EnumC0356b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f31065a = iArr;
                }
            }

            static {
                EnumC0356b enumC0356b = new EnumC0356b("REMOVED", 0);
                REMOVED = enumC0356b;
                EnumC0356b enumC0356b2 = new EnumC0356b("VISIBLE", 1);
                VISIBLE = enumC0356b2;
                EnumC0356b enumC0356b3 = new EnumC0356b("GONE", 2);
                GONE = enumC0356b3;
                EnumC0356b enumC0356b4 = new EnumC0356b("INVISIBLE", 3);
                INVISIBLE = enumC0356b4;
                $VALUES = new EnumC0356b[]{enumC0356b, enumC0356b2, enumC0356b3, enumC0356b4};
                Companion = new a();
            }

            public EnumC0356b() {
                throw null;
            }

            public static EnumC0356b valueOf(String str) {
                return (EnumC0356b) Enum.valueOf(EnumC0356b.class, str);
            }

            public static EnumC0356b[] values() {
                return (EnumC0356b[]) $VALUES.clone();
            }

            public final void a(View view) {
                kotlin.jvm.internal.l.g(view, "view");
                int i10 = C0357b.f31065a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (G.M(2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (G.M(2)) {
                        view.toString();
                    }
                    view.setVisibility(0);
                } else if (i10 == 3) {
                    if (G.M(2)) {
                        view.toString();
                    }
                    view.setVisibility(8);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    if (G.M(2)) {
                        view.toString();
                    }
                    view.setVisibility(4);
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f31066a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f31066a = iArr;
            }
        }

        public b(EnumC0356b finalState, a lifecycleImpact, ComponentCallbacksC2867o fragment, p352r2.d dVar) {
            kotlin.jvm.internal.l.g(finalState, "finalState");
            kotlin.jvm.internal.l.g(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.l.g(fragment, "fragment");
            this.f31058a = finalState;
            this.f31059b = lifecycleImpact;
            this.f31060c = fragment;
            this.f31061d = new ArrayList();
            this.f31062e = new LinkedHashSet();
            dVar.a(new J4.Y(this, 4));
        }

        public final void a() {
            if (this.f31063f) {
                return;
            }
            this.f31063f = true;
            LinkedHashSet linkedHashSet = this.f31062e;
            if (linkedHashSet.isEmpty()) {
                b();
                return;
            }
            for (p352r2.d dVar : p042bi.v.Q0(linkedHashSet)) {
                synchronized (dVar) {
                    try {
                        if (!dVar.f74664a) {
                            dVar.f74664a = true;
                            dVar.f74666c = true;
                            r2.d.a aVar = dVar.f74665b;
                            if (aVar != null) {
                                try {
                                    aVar.onCancel();
                                } catch (Throwable th2) {
                                    synchronized (dVar) {
                                        dVar.f74666c = false;
                                        dVar.notifyAll();
                                        throw th2;
                                    }
                                }
                            }
                            synchronized (dVar) {
                                dVar.f74666c = false;
                                dVar.notifyAll();
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }

        public void b() {
            if (this.f31064g) {
                return;
            }
            if (G.M(2)) {
                toString();
            }
            this.f31064g = true;
            Iterator it = this.f31061d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void c(EnumC0356b finalState, a lifecycleImpact) {
            kotlin.jvm.internal.l.g(finalState, "finalState");
            kotlin.jvm.internal.l.g(lifecycleImpact, "lifecycleImpact");
            int i10 = c.f31066a[lifecycleImpact.ordinal()];
            ComponentCallbacksC2867o componentCallbacksC2867o = this.f31060c;
            if (i10 == 1) {
                if (this.f31058a == EnumC0356b.REMOVED) {
                    if (G.M(2)) {
                        Objects.toString(componentCallbacksC2867o);
                        Objects.toString(this.f31059b);
                    }
                    this.f31058a = EnumC0356b.VISIBLE;
                    this.f31059b = a.ADDING;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (G.M(2)) {
                    Objects.toString(componentCallbacksC2867o);
                    Objects.toString(this.f31058a);
                    Objects.toString(this.f31059b);
                }
                this.f31058a = EnumC0356b.REMOVED;
                this.f31059b = a.REMOVING;
                return;
            }
            if (i10 == 3 && this.f31058a != EnumC0356b.REMOVED) {
                if (G.M(2)) {
                    Objects.toString(componentCallbacksC2867o);
                    Objects.toString(this.f31058a);
                    finalState.toString();
                }
                this.f31058a = finalState;
            }
        }

        public final String toString() {
            StringBuilder sbH = C1151a.h("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
            sbH.append(this.f31058a);
            sbH.append(" lifecycleImpact = ");
            sbH.append(this.f31059b);
            sbH.append(" fragment = ");
            sbH.append(this.f31060c);
            sbH.append('}');
            return sbH.toString();
        }

        public void d() {
        }
    }
}
