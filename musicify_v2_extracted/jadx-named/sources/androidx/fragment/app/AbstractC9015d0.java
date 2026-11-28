package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.RunnableC0509X;
import p118F9.C1357c;
import p150H.C1787a;
import p196J4.C2658Y;
import p843r2.C22903d;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.fragment.app.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9015d0 {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f31514a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f31515b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f31516c;

    /* JADX INFO: renamed from: d */
    public boolean f31517d;

    /* JADX INFO: renamed from: e */
    public boolean f31518e;

    /* JADX INFO: renamed from: androidx.fragment.app.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: h */
        public final C8997O f31519h;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(b.EnumC26089b finalState, b.a lifecycleImpact, C8997O c8997o, C22903d c22903d) {
            C19981l.m26525g(finalState, "finalState");
            C19981l.m26525g(lifecycleImpact, "lifecycleImpact");
            ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
            C19981l.m26524f(componentCallbacksC9028o, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, componentCallbacksC9028o, c22903d);
            this.f31519h = c8997o;
        }

        @Override // androidx.fragment.app.AbstractC9015d0.b
        /* JADX INFO: renamed from: b */
        public final void mo12317b() {
            super.mo12317b();
            this.f31519h.m12252i();
        }

        @Override // androidx.fragment.app.AbstractC9015d0.b
        /* JADX INFO: renamed from: d */
        public final void mo12318d() {
            b.a aVar = this.f31521b;
            b.a aVar2 = b.a.ADDING;
            C8997O c8997o = this.f31519h;
            if (aVar != aVar2) {
                if (aVar == b.a.REMOVING) {
                    ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
                    C19981l.m26524f(componentCallbacksC9028o, "fragmentStateManager.fragment");
                    View viewRequireView = componentCallbacksC9028o.requireView();
                    C19981l.m26524f(viewRequireView, "fragment.requireView()");
                    if (AbstractC8989G.m12151M(2)) {
                        Objects.toString(viewRequireView.findFocus());
                        viewRequireView.toString();
                        componentCallbacksC9028o.toString();
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            ComponentCallbacksC9028o componentCallbacksC9028o2 = c8997o.f31424c;
            C19981l.m26524f(componentCallbacksC9028o2, "fragmentStateManager.fragment");
            View viewFindFocus = componentCallbacksC9028o2.mView.findFocus();
            if (viewFindFocus != null) {
                componentCallbacksC9028o2.setFocusedView(viewFindFocus);
                if (AbstractC8989G.m12151M(2)) {
                    viewFindFocus.toString();
                    componentCallbacksC9028o2.toString();
                }
            }
            View viewRequireView2 = this.f31522c.requireView();
            C19981l.m26524f(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                c8997o.m12244a();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(componentCallbacksC9028o2.getPostOnViewCreatedAlpha());
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d0$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31529a;

        static {
            int[] iArr = new int[b.a.values().length];
            try {
                iArr[b.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f31529a = iArr;
        }
    }

    public AbstractC9015d0(ViewGroup container) {
        C19981l.m26525g(container, "container");
        this.f31514a = container;
        this.f31515b = new ArrayList();
        this.f31516c = new ArrayList();
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC9015d0 m12309f(ViewGroup container, AbstractC8989G fragmentManager) {
        C19981l.m26525g(container, "container");
        C19981l.m26525g(fragmentManager, "fragmentManager");
        C19981l.m26524f(fragmentManager.m12164L(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof AbstractC9015d0) {
            return (AbstractC9015d0) tag;
        }
        C9022i c9022i = new C9022i(container);
        container.setTag(R.id.special_effects_controller_view_tag, c9022i);
        return c9022i;
    }

    /* JADX INFO: renamed from: a */
    public final void m12310a(b.EnumC26089b enumC26089b, b.a aVar, C8997O c8997o) {
        synchronized (this.f31515b) {
            C22903d c22903d = new C22903d();
            ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
            C19981l.m26524f(componentCallbacksC9028o, "fragmentStateManager.fragment");
            b bVarM12313d = m12313d(componentCallbacksC9028o);
            if (bVarM12313d != null) {
                bVarM12313d.m12320c(enumC26089b, aVar);
                return;
            }
            final a aVar2 = new a(enumC26089b, aVar, c8997o, c22903d);
            this.f31515b.add(aVar2);
            aVar2.f31523d.add(new Runnable() { // from class: androidx.fragment.app.c0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC9015d0 this$0 = this.f31509a;
                    C19981l.m26525g(this$0, "this$0");
                    AbstractC9015d0.a aVar3 = aVar2;
                    if (this$0.f31515b.contains(aVar3)) {
                        AbstractC9015d0.b.EnumC26089b enumC26089b2 = aVar3.f31520a;
                        View view = aVar3.f31522c.mView;
                        C19981l.m26524f(view, "operation.fragment.mView");
                        enumC26089b2.m12321a(view);
                    }
                }
            });
            aVar2.f31523d.add(new RunnableC0509X(this, 2, aVar2));
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo12311b(ArrayList arrayList, boolean z10);

    /* JADX INFO: renamed from: c */
    public final void m12312c() {
        if (this.f31518e) {
            return;
        }
        ViewGroup viewGroup = this.f31514a;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (!viewGroup.isAttachedToWindow()) {
            m12314e();
            this.f31517d = false;
            return;
        }
        synchronized (this.f31515b) {
            try {
                if (!this.f31515b.isEmpty()) {
                    ArrayList<b> arrayListM14428O0 = C10083v.m14428O0(this.f31516c);
                    this.f31516c.clear();
                    for (b bVar : arrayListM14428O0) {
                        if (AbstractC8989G.m12151M(2)) {
                            Objects.toString(bVar);
                        }
                        bVar.m12319a();
                        if (!bVar.f31526g) {
                            this.f31516c.add(bVar);
                        }
                    }
                    m12316h();
                    ArrayList arrayListM14428O1 = C10083v.m14428O0(this.f31515b);
                    this.f31515b.clear();
                    this.f31516c.addAll(arrayListM14428O1);
                    AbstractC8989G.m12151M(2);
                    Iterator it = arrayListM14428O1.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).mo12318d();
                    }
                    mo12311b(arrayListM14428O1, this.f31517d);
                    this.f31517d = false;
                    AbstractC8989G.m12151M(2);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final b m12313d(ComponentCallbacksC9028o componentCallbacksC9028o) {
        Object next;
        Iterator it = this.f31515b.iterator();
        while (it.hasNext()) {
            next = it.next();
            b bVar = (b) next;
            if (C19981l.m26521c(bVar.f31522c, componentCallbacksC9028o) && !bVar.f31525f) {
                return (b) next;
            }
        }
        next = null;
        return (b) next;
    }

    /* JADX INFO: renamed from: e */
    public final void m12314e() {
        AbstractC8989G.m12151M(2);
        ViewGroup viewGroup = this.f31514a;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f31515b) {
            try {
                m12316h();
                Iterator it = this.f31515b.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).mo12318d();
                }
                for (b bVar : C10083v.m14428O0(this.f31516c)) {
                    if (AbstractC8989G.m12151M(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.f31514a);
                        }
                        Objects.toString(bVar);
                    }
                    bVar.m12319a();
                }
                for (b bVar2 : C10083v.m14428O0(this.f31515b)) {
                    if (AbstractC8989G.m12151M(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.f31514a);
                        }
                        Objects.toString(bVar2);
                    }
                    bVar2.m12319a();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12315g() {
        Object objPrevious;
        synchronized (this.f31515b) {
            try {
                m12316h();
                ArrayList arrayList = this.f31515b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    b bVar = (b) objPrevious;
                    b.EnumC26089b.a aVar = b.EnumC26089b.Companion;
                    View view = bVar.f31522c.mView;
                    C19981l.m26524f(view, "operation.fragment.mView");
                    aVar.getClass();
                    b.EnumC26089b enumC26089bM12322a = b.EnumC26089b.a.m12322a(view);
                    b.EnumC26089b enumC26089b = bVar.f31520a;
                    b.EnumC26089b enumC26089b2 = b.EnumC26089b.VISIBLE;
                    if (enumC26089b == enumC26089b2 && enumC26089bM12322a != enumC26089b2) {
                        break;
                    }
                }
                b bVar2 = (b) objPrevious;
                ComponentCallbacksC9028o componentCallbacksC9028o = bVar2 != null ? bVar2.f31522c : null;
                this.f31518e = componentCallbacksC9028o != null ? componentCallbacksC9028o.isPostponed() : false;
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12316h() {
        for (b bVar : this.f31515b) {
            if (bVar.f31521b == b.a.ADDING) {
                View viewRequireView = bVar.f31522c.requireView();
                C19981l.m26524f(viewRequireView, "fragment.requireView()");
                b.EnumC26089b.a aVar = b.EnumC26089b.Companion;
                int visibility = viewRequireView.getVisibility();
                aVar.getClass();
                bVar.m12320c(b.EnumC26089b.a.m12323b(visibility), b.a.NONE);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public EnumC26089b f31520a;

        /* JADX INFO: renamed from: b */
        public a f31521b;

        /* JADX INFO: renamed from: c */
        public final ComponentCallbacksC9028o f31522c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f31523d;

        /* JADX INFO: renamed from: e */
        public final LinkedHashSet f31524e;

        /* JADX INFO: renamed from: f */
        public boolean f31525f;

        /* JADX INFO: renamed from: g */
        public boolean f31526g;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: androidx.fragment.app.d0$b$a */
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
        public static final class EnumC26089b {
            private static final /* synthetic */ EnumC26089b[] $VALUES;
            public static final a Companion;
            public static final EnumC26089b GONE;
            public static final EnumC26089b INVISIBLE;
            public static final EnumC26089b REMOVED;
            public static final EnumC26089b VISIBLE;

            /* JADX INFO: renamed from: androidx.fragment.app.d0$b$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a {
                /* JADX INFO: renamed from: a */
                public static EnumC26089b m12322a(View view) {
                    C19981l.m26525g(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? EnumC26089b.INVISIBLE : m12323b(view.getVisibility());
                }

                /* JADX INFO: renamed from: b */
                public static EnumC26089b m12323b(int i10) {
                    if (i10 == 0) {
                        return EnumC26089b.VISIBLE;
                    }
                    if (i10 == 4) {
                        return EnumC26089b.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return EnumC26089b.GONE;
                    }
                    throw new IllegalArgumentException(C1357c.m2282a(i10, "Unknown visibility "));
                }
            }

            /* JADX INFO: renamed from: androidx.fragment.app.d0$b$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C26090b {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f31527a;

                static {
                    int[] iArr = new int[EnumC26089b.values().length];
                    try {
                        iArr[EnumC26089b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC26089b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC26089b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[EnumC26089b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f31527a = iArr;
                }
            }

            static {
                EnumC26089b enumC26089b = new EnumC26089b("REMOVED", 0);
                REMOVED = enumC26089b;
                EnumC26089b enumC26089b2 = new EnumC26089b("VISIBLE", 1);
                VISIBLE = enumC26089b2;
                EnumC26089b enumC26089b3 = new EnumC26089b("GONE", 2);
                GONE = enumC26089b3;
                EnumC26089b enumC26089b4 = new EnumC26089b("INVISIBLE", 3);
                INVISIBLE = enumC26089b4;
                $VALUES = new EnumC26089b[]{enumC26089b, enumC26089b2, enumC26089b3, enumC26089b4};
                Companion = new a();
            }

            public EnumC26089b() {
                throw null;
            }

            public static EnumC26089b valueOf(String str) {
                return (EnumC26089b) Enum.valueOf(EnumC26089b.class, str);
            }

            public static EnumC26089b[] values() {
                return (EnumC26089b[]) $VALUES.clone();
            }

            /* JADX INFO: renamed from: a */
            public final void m12321a(View view) {
                C19981l.m26525g(view, "view");
                int i10 = C26090b.f31527a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (AbstractC8989G.m12151M(2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (AbstractC8989G.m12151M(2)) {
                        view.toString();
                    }
                    view.setVisibility(0);
                } else if (i10 == 3) {
                    if (AbstractC8989G.m12151M(2)) {
                        view.toString();
                    }
                    view.setVisibility(8);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    if (AbstractC8989G.m12151M(2)) {
                        view.toString();
                    }
                    view.setVisibility(4);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.d0$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f31528a;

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
                f31528a = iArr;
            }
        }

        public b(EnumC26089b finalState, a lifecycleImpact, ComponentCallbacksC9028o fragment, C22903d c22903d) {
            C19981l.m26525g(finalState, "finalState");
            C19981l.m26525g(lifecycleImpact, "lifecycleImpact");
            C19981l.m26525g(fragment, "fragment");
            this.f31520a = finalState;
            this.f31521b = lifecycleImpact;
            this.f31522c = fragment;
            this.f31523d = new ArrayList();
            this.f31524e = new LinkedHashSet();
            c22903d.m29231a(new C2658Y(this, 4));
        }

        /* JADX INFO: renamed from: a */
        public final void m12319a() {
            if (this.f31525f) {
                return;
            }
            this.f31525f = true;
            LinkedHashSet linkedHashSet = this.f31524e;
            if (linkedHashSet.isEmpty()) {
                mo12317b();
                return;
            }
            for (C22903d c22903d : C10083v.m14431Q0(linkedHashSet)) {
                synchronized (c22903d) {
                    try {
                        if (!c22903d.f76382a) {
                            c22903d.f76382a = true;
                            c22903d.f76384c = true;
                            C22903d.a aVar = c22903d.f76383b;
                            if (aVar != null) {
                                try {
                                    aVar.onCancel();
                                } catch (Throwable th2) {
                                    synchronized (c22903d) {
                                        c22903d.f76384c = false;
                                        c22903d.notifyAll();
                                        throw th2;
                                    }
                                }
                            }
                            synchronized (c22903d) {
                                c22903d.f76384c = false;
                                c22903d.notifyAll();
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo12317b() {
            if (this.f31526g) {
                return;
            }
            if (AbstractC8989G.m12151M(2)) {
                toString();
            }
            this.f31526g = true;
            Iterator it = this.f31523d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m12320c(EnumC26089b finalState, a lifecycleImpact) {
            C19981l.m26525g(finalState, "finalState");
            C19981l.m26525g(lifecycleImpact, "lifecycleImpact");
            int i10 = c.f31528a[lifecycleImpact.ordinal()];
            ComponentCallbacksC9028o componentCallbacksC9028o = this.f31522c;
            if (i10 == 1) {
                if (this.f31520a == EnumC26089b.REMOVED) {
                    if (AbstractC8989G.m12151M(2)) {
                        Objects.toString(componentCallbacksC9028o);
                        Objects.toString(this.f31521b);
                    }
                    this.f31520a = EnumC26089b.VISIBLE;
                    this.f31521b = a.ADDING;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (AbstractC8989G.m12151M(2)) {
                    Objects.toString(componentCallbacksC9028o);
                    Objects.toString(this.f31520a);
                    Objects.toString(this.f31521b);
                }
                this.f31520a = EnumC26089b.REMOVED;
                this.f31521b = a.REMOVING;
                return;
            }
            if (i10 == 3 && this.f31520a != EnumC26089b.REMOVED) {
                if (AbstractC8989G.m12151M(2)) {
                    Objects.toString(componentCallbacksC9028o);
                    Objects.toString(this.f31520a);
                    finalState.toString();
                }
                this.f31520a = finalState;
            }
        }

        public final String toString() {
            StringBuilder sbM3022h = C1787a.m3022h("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
            sbM3022h.append(this.f31520a);
            sbM3022h.append(" lifecycleImpact = ");
            sbM3022h.append(this.f31521b);
            sbM3022h.append(" fragment = ");
            sbM3022h.append(this.f31522c);
            sbM3022h.append('}');
            return sbM3022h.toString();
        }

        /* JADX INFO: renamed from: d */
        public void mo12318d() {
        }
    }
}
