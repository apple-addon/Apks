package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.transition.Transition;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p047C3.RunnableC0516c;
import p047C3.RunnableC0520e;
import p108F.C1199a;
import p725k2.AbstractC19663w;
import p843r2.C22903d;
import p943x2.C24861E;
import p943x2.C24863G;
import p943x2.C24873Q;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: renamed from: androidx.fragment.app.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9022i extends AbstractC9015d0 {

    /* JADX INFO: renamed from: androidx.fragment.app.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: c */
        public final boolean f31541c;

        /* JADX INFO: renamed from: d */
        public boolean f31542d;

        /* JADX INFO: renamed from: e */
        public C9034u.a f31543e;

        public a(AbstractC9015d0.b bVar, C22903d c22903d, boolean z10) {
            super(bVar, c22903d);
            this.f31541c = z10;
        }

        /* JADX WARN: Code duplicated, block: B:74:0x00f5 A[Catch: RuntimeException -> 0x00fb, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00fb, blocks: (B:72:0x00ef, B:74:0x00f5), top: B:85:0x00ef }] */
        /* JADX INFO: renamed from: c */
        public final C9034u.a m12326c(Context context) {
            int enterAnim;
            C9034u.a aVar;
            Animator animatorLoadAnimator;
            int iM12353a;
            if (this.f31542d) {
                return this.f31543e;
            }
            AbstractC9015d0.b bVar = this.f31544a;
            boolean z10 = bVar.f31520a == AbstractC9015d0.b.EnumC26089b.VISIBLE;
            ComponentCallbacksC9028o componentCallbacksC9028o = bVar.f31522c;
            int nextTransition = componentCallbacksC9028o.getNextTransition();
            if (this.f31541c) {
                enterAnim = z10 ? componentCallbacksC9028o.getPopEnterAnim() : componentCallbacksC9028o.getPopExitAnim();
            } else {
                enterAnim = z10 ? componentCallbacksC9028o.getEnterAnim() : componentCallbacksC9028o.getExitAnim();
            }
            componentCallbacksC9028o.setAnimations(0, 0, 0, 0);
            ViewGroup viewGroup = componentCallbacksC9028o.mContainer;
            C9034u.a aVar2 = null;
            if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                componentCallbacksC9028o.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
            }
            ViewGroup viewGroup2 = componentCallbacksC9028o.mContainer;
            if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
                Animation animationOnCreateAnimation = componentCallbacksC9028o.onCreateAnimation(nextTransition, z10, enterAnim);
                if (animationOnCreateAnimation != null) {
                    aVar2 = new C9034u.a(animationOnCreateAnimation);
                } else {
                    Animator animatorOnCreateAnimator = componentCallbacksC9028o.onCreateAnimator(nextTransition, z10, enterAnim);
                    if (animatorOnCreateAnimator != null) {
                        aVar2 = new C9034u.a(animatorOnCreateAnimator);
                    } else {
                        if (enterAnim == 0 && nextTransition != 0) {
                            if (nextTransition == 4097) {
                                iM12353a = z10 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                            } else if (nextTransition == 8194) {
                                iM12353a = z10 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                            } else if (nextTransition == 8197) {
                                iM12353a = z10 ? C9034u.m12353a(context, android.R.attr.activityCloseEnterAnimation) : C9034u.m12353a(context, android.R.attr.activityCloseExitAnimation);
                            } else if (nextTransition == 4099) {
                                iM12353a = z10 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                            } else if (nextTransition != 4100) {
                                iM12353a = -1;
                            } else {
                                iM12353a = z10 ? C9034u.m12353a(context, android.R.attr.activityOpenEnterAnimation) : C9034u.m12353a(context, android.R.attr.activityOpenExitAnimation);
                            }
                            enterAnim = iM12353a;
                        }
                        if (enterAnim != 0) {
                            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                            if (zEquals) {
                                try {
                                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation != null) {
                                        aVar = new C9034u.a(animationLoadAnimation);
                                        aVar2 = aVar;
                                    }
                                } catch (Resources.NotFoundException e10) {
                                    throw e10;
                                } catch (RuntimeException unused) {
                                    try {
                                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                        if (animatorLoadAnimator != null) {
                                            aVar = new C9034u.a(animatorLoadAnimator);
                                            aVar2 = aVar;
                                        }
                                    } catch (RuntimeException e11) {
                                        if (zEquals) {
                                            throw e11;
                                        }
                                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                        if (animationLoadAnimation2 != null) {
                                            aVar2 = new C9034u.a(animationLoadAnimation2);
                                        }
                                    }
                                }
                            } else {
                                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                if (animatorLoadAnimator != null) {
                                    aVar = new C9034u.a(animatorLoadAnimator);
                                    aVar2 = aVar;
                                }
                            }
                        }
                    }
                }
            }
            this.f31543e = aVar2;
            this.f31542d = true;
            return aVar2;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final AbstractC9015d0.b f31544a;

        /* JADX INFO: renamed from: b */
        public final C22903d f31545b;

        public b(AbstractC9015d0.b bVar, C22903d c22903d) {
            this.f31544a = bVar;
            this.f31545b = c22903d;
        }

        /* JADX INFO: renamed from: a */
        public final void m12327a() {
            AbstractC9015d0.b bVar = this.f31544a;
            C22903d c22903d = this.f31545b;
            LinkedHashSet linkedHashSet = bVar.f31524e;
            if (linkedHashSet.remove(c22903d) && linkedHashSet.isEmpty()) {
                bVar.mo12317b();
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m12328b() {
            AbstractC9015d0.b.EnumC26089b.a aVar = AbstractC9015d0.b.EnumC26089b.Companion;
            AbstractC9015d0.b bVar = this.f31544a;
            View view = bVar.f31522c.mView;
            C19981l.m26524f(view, "operation.fragment.mView");
            aVar.getClass();
            AbstractC9015d0.b.EnumC26089b enumC26089bM12322a = AbstractC9015d0.b.EnumC26089b.a.m12322a(view);
            AbstractC9015d0.b.EnumC26089b enumC26089b = bVar.f31520a;
            if (enumC26089bM12322a == enumC26089b) {
                return true;
            }
            AbstractC9015d0.b.EnumC26089b enumC26089b2 = AbstractC9015d0.b.EnumC26089b.VISIBLE;
            return (enumC26089bM12322a == enumC26089b2 || enumC26089b == enumC26089b2) ? false : true;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends b {

        /* JADX INFO: renamed from: c */
        public final Object f31546c;

        /* JADX INFO: renamed from: d */
        public final boolean f31547d;

        /* JADX INFO: renamed from: e */
        public final Object f31548e;

        public c(AbstractC9015d0.b bVar, C22903d c22903d, boolean z10, boolean z11) {
            super(bVar, c22903d);
            AbstractC9015d0.b.EnumC26089b enumC26089b = bVar.f31520a;
            AbstractC9015d0.b.EnumC26089b enumC26089b2 = AbstractC9015d0.b.EnumC26089b.VISIBLE;
            ComponentCallbacksC9028o componentCallbacksC9028o = bVar.f31522c;
            this.f31546c = enumC26089b == enumC26089b2 ? z10 ? componentCallbacksC9028o.getReenterTransition() : componentCallbacksC9028o.getEnterTransition() : z10 ? componentCallbacksC9028o.getReturnTransition() : componentCallbacksC9028o.getExitTransition();
            this.f31547d = bVar.f31520a == enumC26089b2 ? z10 ? componentCallbacksC9028o.getAllowReturnTransitionOverlap() : componentCallbacksC9028o.getAllowEnterTransitionOverlap() : true;
            this.f31548e = z11 ? z10 ? componentCallbacksC9028o.getSharedElementReturnTransition() : componentCallbacksC9028o.getSharedElementEnterTransition() : null;
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC9006Y m12329c() {
            Object obj = this.f31546c;
            AbstractC9006Y abstractC9006YM12330d = m12330d(obj);
            Object obj2 = this.f31548e;
            AbstractC9006Y abstractC9006YM12330d2 = m12330d(obj2);
            if (abstractC9006YM12330d == null || abstractC9006YM12330d2 == null || abstractC9006YM12330d == abstractC9006YM12330d2) {
                return abstractC9006YM12330d == null ? abstractC9006YM12330d2 : abstractC9006YM12330d;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f31544a.f31522c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
        }

        /* JADX INFO: renamed from: d */
        public final AbstractC9006Y m12330d(Object obj) {
            if (obj == null) {
                return null;
            }
            C9002U c9002u = C9001T.f31465a;
            if (c9002u != null && (obj instanceof Transition)) {
                return c9002u;
            }
            AbstractC9006Y abstractC9006Y = C9001T.f31466b;
            if (abstractC9006Y != null && abstractC9006Y.mo12278e(obj)) {
                return abstractC9006Y;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f31544a.f31522c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m12324i(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i10 = C24863G.f84641a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt.getVisibility() == 0) {
                m12324i(childAt, arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m12325j(C1199a c1199a, View view) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        String strM30936e = C24861E.d.m30936e(view);
        if (strM30936e != null) {
            c1199a.put(strM30936e, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    m12325j(c1199a, childAt);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:189:0x0589  */
    /* JADX WARN: Code duplicated, block: B:191:0x058e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0594  */
    /* JADX WARN: Code duplicated, block: B:196:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:198:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:260:0x0754  */
    /* JADX WARN: Code duplicated, block: B:264:0x0766  */
    /* JADX WARN: Code duplicated, block: B:267:0x0773  */
    /* JADX WARN: Code duplicated, block: B:270:0x077b  */
    /* JADX WARN: Code duplicated, block: B:274:0x0792  */
    /* JADX WARN: Code duplicated, block: B:279:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:280:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:282:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:285:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:290:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:294:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:299:0x080c  */
    /* JADX WARN: Code duplicated, block: B:303:0x0820  */
    /* JADX WARN: Code duplicated, block: B:305:0x0824  */
    /* JADX WARN: Code duplicated, block: B:307:0x082a  */
    /* JADX WARN: Code duplicated, block: B:308:0x0831  */
    /* JADX WARN: Code duplicated, block: B:310:0x084a  */
    /* JADX WARN: Code duplicated, block: B:319:0x086e A[LOOP:10: B:317:0x0868->B:319:0x086e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:322:0x088c  */
    /* JADX WARN: Code duplicated, block: B:356:0x079a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0761 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x076f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0777 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x078c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0804 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x07f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x0813 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x0806 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x085e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x0858 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.AbstractC9015d0
    /* JADX INFO: renamed from: b */
    public final void mo12311b(ArrayList arrayList, final boolean z10) {
        String str;
        Object next;
        Object objPrevious;
        ArrayList<a> arrayList2;
        LinkedHashMap linkedHashMap;
        ArrayList<AbstractC9015d0.b> arrayList3;
        AbstractC9015d0.b bVar;
        boolean z11;
        ArrayList arrayList4;
        C1199a c1199a;
        int i10;
        int i11;
        C1199a c1199a2;
        ArrayList arrayList5;
        View view;
        String str2;
        ArrayList arrayList6;
        LinkedHashMap linkedHashMap2;
        ArrayList<View> arrayList7;
        Rect rect;
        ArrayList<String> arrayList8;
        View view2;
        int i12;
        boolean zContainsValue;
        Context context;
        ArrayList<a> arrayList9;
        boolean z12;
        boolean z13;
        AbstractC9015d0.b bVar2;
        ComponentCallbacksC9028o componentCallbacksC9028o;
        View view3;
        C9034u.a aVarM12326c;
        Animation animation;
        C9034u.a aVarM12326c2;
        Animator animator;
        AbstractC9015d0.b bVar3;
        boolean zM26521c;
        ComponentCallbacksC9028o componentCallbacksC9028o2;
        boolean z14;
        Iterator it = arrayList.iterator();
        while (true) {
            str = "operation.fragment.mView";
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AbstractC9015d0.b bVar4 = (AbstractC9015d0.b) next;
            AbstractC9015d0.b.EnumC26089b.a aVar = AbstractC9015d0.b.EnumC26089b.Companion;
            View view4 = bVar4.f31522c.mView;
            C19981l.m26524f(view4, "operation.fragment.mView");
            aVar.getClass();
            AbstractC9015d0.b.EnumC26089b enumC26089bM12322a = AbstractC9015d0.b.EnumC26089b.a.m12322a(view4);
            AbstractC9015d0.b.EnumC26089b enumC26089b = AbstractC9015d0.b.EnumC26089b.VISIBLE;
            if (enumC26089bM12322a == enumC26089b && bVar4.f31520a != enumC26089b) {
                break;
            }
        }
        final AbstractC9015d0.b bVar5 = (AbstractC9015d0.b) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            AbstractC9015d0.b bVar6 = (AbstractC9015d0.b) objPrevious;
            AbstractC9015d0.b.EnumC26089b.a aVar2 = AbstractC9015d0.b.EnumC26089b.Companion;
            View view5 = bVar6.f31522c.mView;
            C19981l.m26524f(view5, "operation.fragment.mView");
            aVar2.getClass();
            AbstractC9015d0.b.EnumC26089b enumC26089bM12322a2 = AbstractC9015d0.b.EnumC26089b.a.m12322a(view5);
            AbstractC9015d0.b.EnumC26089b enumC26089b2 = AbstractC9015d0.b.EnumC26089b.VISIBLE;
            if (enumC26089bM12322a2 != enumC26089b2 && bVar6.f31520a == enumC26089b2) {
                break;
            }
        }
        final AbstractC9015d0.b bVar7 = (AbstractC9015d0.b) objPrevious;
        int i13 = 2;
        if (AbstractC8989G.m12151M(2)) {
            Objects.toString(bVar5);
            Objects.toString(bVar7);
        }
        ArrayList arrayList10 = new ArrayList();
        ArrayList<c> arrayList11 = new ArrayList();
        final ArrayList arrayListM14428O0 = C10083v.m14428O0(arrayList);
        ComponentCallbacksC9028o componentCallbacksC9028o3 = ((AbstractC9015d0.b) C10083v.m14456l0(arrayList)).f31522c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ComponentCallbacksC9028o.k kVar = ((AbstractC9015d0.b) it2.next()).f31522c.mAnimationInfo;
            ComponentCallbacksC9028o.k kVar2 = componentCallbacksC9028o3.mAnimationInfo;
            kVar.f31579b = kVar2.f31579b;
            kVar.f31580c = kVar2.f31580c;
            kVar.f31581d = kVar2.f31581d;
            kVar.f31582e = kVar2.f31582e;
            i13 = i13;
        }
        int i14 = i13;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            final AbstractC9015d0.b bVar8 = (AbstractC9015d0.b) it3.next();
            C22903d c22903d = new C22903d();
            bVar8.mo12318d();
            LinkedHashSet linkedHashSet = bVar8.f31524e;
            linkedHashSet.add(c22903d);
            arrayList10.add(new a(bVar8, c22903d, z10));
            C22903d c22903d2 = new C22903d();
            bVar8.mo12318d();
            linkedHashSet.add(c22903d2);
            arrayList11.add(new c(bVar8, c22903d2, z10, !z10 ? bVar8 != bVar7 : bVar8 != bVar5));
            bVar8.f31523d.add(new Runnable() { // from class: androidx.fragment.app.d
                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList arrayList12 = arrayListM14428O0;
                    AbstractC9015d0.b bVar9 = bVar8;
                    C9022i this$0 = this;
                    C19981l.m26525g(this$0, "this$0");
                    if (arrayList12.contains(bVar9)) {
                        arrayList12.remove(bVar9);
                        View view6 = bVar9.f31522c.mView;
                        AbstractC9015d0.b.EnumC26089b enumC26089b3 = bVar9.f31520a;
                        C19981l.m26524f(view6, "view");
                        enumC26089b3.m12321a(view6);
                    }
                }
            });
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList12 = new ArrayList();
        for (Object obj : arrayList11) {
            if (!((c) obj).m12328b()) {
                arrayList12.add(obj);
            }
        }
        ArrayList<c> arrayList13 = new ArrayList();
        for (Object obj2 : arrayList12) {
            if (((c) obj2).m12329c() != null) {
                arrayList13.add(obj2);
            }
        }
        AbstractC9006Y abstractC9006Y = null;
        for (c cVar : arrayList13) {
            AbstractC9006Y abstractC9006YM12329c = cVar.m12329c();
            if (abstractC9006Y != null && abstractC9006YM12329c != abstractC9006Y) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + cVar.f31544a.f31522c + " returned Transition " + cVar.f31546c + " which uses a different Transition type than other Fragments.").toString());
            }
            abstractC9006Y = abstractC9006YM12329c;
        }
        ViewGroup viewGroup = this.f31514a;
        if (abstractC9006Y == null) {
            for (c cVar2 : arrayList11) {
                linkedHashMap3.put(cVar2.f31544a, Boolean.FALSE);
                cVar2.m12327a();
            }
            arrayList2 = arrayList10;
            linkedHashMap = linkedHashMap3;
            bVar = bVar7;
            arrayList3 = arrayListM14428O0;
        } else {
            View view6 = new View(viewGroup.getContext());
            Rect rect2 = new Rect();
            ArrayList<View> arrayList14 = new ArrayList<>();
            ArrayList<View> arrayList15 = new ArrayList<>();
            C1199a c1199a3 = new C1199a();
            Iterator it4 = arrayList11.iterator();
            arrayList2 = arrayList10;
            View view7 = null;
            Object obj3 = null;
            boolean z15 = false;
            while (it4.hasNext()) {
                arrayList11 = arrayList11;
                Object obj4 = ((c) it4.next()).f31548e;
                if (obj4 == null || bVar5 == null || bVar7 == null) {
                    str2 = str;
                    arrayList6 = arrayListM14428O0;
                    linkedHashMap2 = linkedHashMap3;
                    arrayList7 = arrayList15;
                    rect = rect2;
                    abstractC9006Y = abstractC9006Y;
                    view7 = view7;
                    arrayListM14428O0 = arrayList6;
                    rect2 = rect;
                    arrayList15 = arrayList7;
                    linkedHashMap3 = linkedHashMap2;
                    str = str2;
                } else {
                    Object objMo12289r = abstractC9006Y.mo12289r(abstractC9006Y.mo12279f(obj4));
                    ComponentCallbacksC9028o componentCallbacksC9028o4 = bVar7.f31522c;
                    View view8 = view7;
                    ArrayList<String> sharedElementSourceNames = componentCallbacksC9028o4.getSharedElementSourceNames();
                    arrayList6 = arrayListM14428O0;
                    C19981l.m26524f(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ComponentCallbacksC9028o componentCallbacksC9028o5 = bVar5.f31522c;
                    str2 = str;
                    ArrayList<String> sharedElementSourceNames2 = componentCallbacksC9028o5.getSharedElementSourceNames();
                    LinkedHashMap linkedHashMap4 = linkedHashMap3;
                    C19981l.m26524f(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames = componentCallbacksC9028o5.getSharedElementTargetNames();
                    View view9 = view6;
                    C19981l.m26524f(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                    int size = sharedElementTargetNames.size();
                    Rect rect3 = rect2;
                    int i15 = 0;
                    while (i15 < size) {
                        int i16 = size;
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i15));
                        ArrayList<String> arrayList16 = sharedElementTargetNames;
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i15));
                        }
                        i15++;
                        size = i16;
                        sharedElementTargetNames = arrayList16;
                    }
                    ArrayList<String> sharedElementTargetNames2 = componentCallbacksC9028o4.getSharedElementTargetNames();
                    C19981l.m26524f(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                    Pair pair = !z10 ? new Pair(componentCallbacksC9028o5.getExitTransitionCallback(), componentCallbacksC9028o4.getEnterTransitionCallback()) : new Pair(componentCallbacksC9028o5.getEnterTransitionCallback(), componentCallbacksC9028o4.getExitTransitionCallback());
                    AbstractC19663w abstractC19663w = (AbstractC19663w) pair.component1();
                    AbstractC19663w abstractC19663w2 = (AbstractC19663w) pair.component2();
                    int size2 = sharedElementSourceNames.size();
                    int i17 = 0;
                    while (i17 < size2) {
                        c1199a3.put(sharedElementSourceNames.get(i17), sharedElementTargetNames2.get(i17));
                        i17++;
                        abstractC19663w2 = abstractC19663w2;
                    }
                    AbstractC19663w abstractC19663w3 = abstractC19663w2;
                    if (AbstractC8989G.m12151M(i14)) {
                        for (String str3 : sharedElementTargetNames2) {
                        }
                        for (String str4 : sharedElementSourceNames) {
                        }
                    }
                    C1199a c1199a4 = new C1199a();
                    View view10 = componentCallbacksC9028o5.mView;
                    C19981l.m26524f(view10, "firstOut.fragment.mView");
                    m12325j(c1199a4, view10);
                    c1199a4.m2086p(sharedElementSourceNames);
                    if (abstractC19663w != null) {
                        if (AbstractC8989G.m12151M(i14)) {
                            bVar5.toString();
                        }
                        int size3 = sharedElementSourceNames.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i18 = size3 - 1;
                                String str5 = sharedElementSourceNames.get(size3);
                                View view11 = (View) c1199a4.get(str5);
                                if (view11 == null) {
                                    c1199a3.remove(str5);
                                    i12 = i18;
                                } else {
                                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                                    i12 = i18;
                                    if (!C19981l.m26521c(str5, C24861E.d.m30936e(view11))) {
                                        c1199a3.put(C24861E.d.m30936e(view11), (String) c1199a3.remove(str5));
                                    }
                                }
                                if (i12 < 0) {
                                    break;
                                } else {
                                    size3 = i12;
                                }
                            }
                        }
                    } else {
                        c1199a3.m2086p(c1199a4.keySet());
                    }
                    final C1199a c1199a5 = new C1199a();
                    View view12 = componentCallbacksC9028o4.mView;
                    ArrayList<View> arrayList17 = arrayList15;
                    C19981l.m26524f(view12, "lastIn.fragment.mView");
                    m12325j(c1199a5, view12);
                    c1199a5.m2086p(sharedElementTargetNames2);
                    c1199a5.m2086p(c1199a3.values());
                    if (abstractC19663w3 != null) {
                        if (AbstractC8989G.m12151M(i14)) {
                            bVar7.toString();
                        }
                        int size4 = sharedElementTargetNames2.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i19 = size4 - 1;
                                String name = sharedElementTargetNames2.get(size4);
                                View view13 = (View) c1199a5.get(name);
                                if (view13 == null) {
                                    C19981l.m26524f(name, "name");
                                    String strM12272b = C9001T.m12272b(c1199a3, name);
                                    if (strM12272b != null) {
                                        c1199a3.remove(strM12272b);
                                    }
                                    arrayList8 = sharedElementTargetNames2;
                                } else {
                                    WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                                    arrayList8 = sharedElementTargetNames2;
                                    if (!C19981l.m26521c(name, C24861E.d.m30936e(view13))) {
                                        C19981l.m26524f(name, "name");
                                        String strM12272b2 = C9001T.m12272b(c1199a3, name);
                                        if (strM12272b2 != null) {
                                            c1199a3.put(strM12272b2, C24861E.d.m30936e(view13));
                                        }
                                    }
                                }
                                if (i19 < 0) {
                                    break;
                                }
                                size4 = i19;
                                sharedElementTargetNames2 = arrayList8;
                            }
                        } else {
                            arrayList8 = sharedElementTargetNames2;
                        }
                    } else {
                        arrayList8 = sharedElementTargetNames2;
                        C9002U c9002u = C9001T.f31465a;
                        for (int i20 = c1199a3.f3600c - 1; -1 < i20; i20--) {
                            if (!c1199a5.containsKey((String) c1199a3.m2099l(i20))) {
                                c1199a3.mo2097j(i20);
                            }
                        }
                    }
                    C10080s.m14404H(c1199a4.entrySet(), new C9023j(c1199a3.keySet()), false);
                    C10080s.m14404H(c1199a5.entrySet(), new C9023j(c1199a3.values()), false);
                    if (c1199a3.isEmpty()) {
                        arrayList14.clear();
                        arrayList17.clear();
                        arrayList15 = arrayList17;
                        arrayList11 = arrayList11;
                        view7 = view8;
                        arrayListM14428O0 = arrayList6;
                        str = str2;
                        linkedHashMap3 = linkedHashMap4;
                        view6 = view9;
                        rect2 = rect3;
                        obj3 = null;
                    } else {
                        C9001T.m12271a(componentCallbacksC9028o4, componentCallbacksC9028o5, z10, c1199a4);
                        ViewTreeObserverOnPreDrawListenerC24898t.m31047a(viewGroup, new Runnable() { // from class: androidx.fragment.app.g
                            @Override // java.lang.Runnable
                            public final void run() {
                                C1199a c1199a6 = c1199a5;
                                AbstractC9015d0.b bVar9 = bVar7;
                                AbstractC9015d0.b bVar10 = bVar5;
                                C9001T.m12271a(bVar9.f31522c, bVar10.f31522c, z10, c1199a6);
                            }
                        });
                        arrayList14.addAll(c1199a4.values());
                        if (sharedElementSourceNames.isEmpty()) {
                            view7 = view8;
                        } else {
                            view7 = (View) c1199a4.get(sharedElementSourceNames.get(0));
                            abstractC9006Y.mo12284m(view7, objMo12289r);
                        }
                        arrayList7 = arrayList17;
                        arrayList7.addAll(c1199a5.values());
                        if (arrayList8.isEmpty() || (view2 = (View) c1199a5.get(arrayList8.get(0))) == null) {
                            rect = rect3;
                        } else {
                            rect = rect3;
                            ViewTreeObserverOnPreDrawListenerC24898t.m31047a(viewGroup, new RunnableC0516c(abstractC9006Y, view2, rect));
                            z15 = true;
                        }
                        view6 = view9;
                        abstractC9006Y.mo12287p(objMo12289r, view6, arrayList14);
                        AbstractC9006Y abstractC9006Y2 = abstractC9006Y;
                        abstractC9006Y2.mo12283l(objMo12289r, null, null, objMo12289r, arrayList7);
                        Boolean bool = Boolean.TRUE;
                        linkedHashMap2 = linkedHashMap4;
                        linkedHashMap2.put(bVar5, bool);
                        linkedHashMap2.put(bVar7, bool);
                        abstractC9006Y = abstractC9006Y2;
                        obj3 = objMo12289r;
                        arrayListM14428O0 = arrayList6;
                        rect2 = rect;
                        arrayList15 = arrayList7;
                        linkedHashMap3 = linkedHashMap2;
                        str = str2;
                    }
                }
            }
            View view14 = view7;
            String str6 = str;
            ArrayList arrayList18 = arrayList11;
            ArrayList arrayList19 = arrayListM14428O0;
            linkedHashMap = linkedHashMap3;
            ArrayList<View> arrayList20 = arrayList15;
            Rect rect4 = rect2;
            AbstractC9006Y abstractC9006Y3 = abstractC9006Y;
            ArrayList arrayList21 = new ArrayList();
            Iterator it5 = arrayList18.iterator();
            Object objMo12281j = null;
            Object objMo12281j2 = null;
            while (it5.hasNext()) {
                c cVar3 = (c) it5.next();
                boolean zM12328b = cVar3.m12328b();
                it5 = it5;
                AbstractC9015d0.b bVar9 = cVar3.f31544a;
                if (zM12328b) {
                    c1199a2 = c1199a3;
                    linkedHashMap.put(bVar9, Boolean.FALSE);
                    cVar3.m12327a();
                } else {
                    c1199a2 = c1199a3;
                    Object objMo12279f = abstractC9006Y3.mo12279f(cVar3.f31546c);
                    boolean z16 = obj3 != null && (bVar9 == bVar5 || bVar9 == bVar7);
                    if (objMo12279f != null) {
                        ArrayList<View> arrayList22 = arrayList14;
                        final ArrayList<View> arrayList23 = new ArrayList<>();
                        ArrayList<View> arrayList24 = arrayList20;
                        ComponentCallbacksC9028o componentCallbacksC9028o6 = bVar9.f31522c;
                        AbstractC9015d0.b bVar10 = bVar7;
                        View view15 = componentCallbacksC9028o6.mView;
                        Object obj5 = obj3;
                        String str7 = str6;
                        C19981l.m26524f(view15, str7);
                        m12324i(view15, arrayList23);
                        if (z16) {
                            if (bVar9 == bVar5) {
                                arrayList23.removeAll(C10083v.m14433R0(arrayList22));
                            } else {
                                arrayList23.removeAll(C10083v.m14433R0(arrayList24));
                            }
                        }
                        if (arrayList23.isEmpty()) {
                            abstractC9006Y3.mo12275a(view6, objMo12279f);
                            str6 = str7;
                        } else {
                            abstractC9006Y3.mo12276b(objMo12279f, arrayList23);
                            abstractC9006Y3.mo12283l(objMo12279f, objMo12279f, arrayList23, null, null);
                            str6 = str7;
                            if (bVar9.f31520a == AbstractC9015d0.b.EnumC26089b.GONE) {
                                arrayList5 = arrayList19;
                                arrayList5.remove(bVar9);
                                ArrayList<View> arrayList25 = new ArrayList<>(arrayList23);
                                arrayList25.remove(componentCallbacksC9028o6.mView);
                                abstractC9006Y3.mo12282k(objMo12279f, componentCallbacksC9028o6.mView, arrayList25);
                                ViewTreeObserverOnPreDrawListenerC24898t.m31047a(viewGroup, new Runnable() { // from class: androidx.fragment.app.h
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C9001T.m12273c(4, arrayList23);
                                    }
                                });
                            }
                            if (bVar9.f31520a == AbstractC9015d0.b.EnumC26089b.VISIBLE) {
                                arrayList21.addAll(arrayList23);
                                if (z15) {
                                    abstractC9006Y3.mo12285n(objMo12279f, rect4);
                                }
                                view = view14;
                            } else {
                                view = view14;
                                abstractC9006Y3.mo12284m(view, objMo12279f);
                            }
                            linkedHashMap.put(bVar9, Boolean.TRUE);
                            if (cVar3.f31547d) {
                                objMo12281j = abstractC9006Y3.mo12281j(objMo12281j, objMo12279f);
                            } else {
                                objMo12281j2 = abstractC9006Y3.mo12281j(objMo12281j2, objMo12279f);
                            }
                            view14 = view;
                            arrayList19 = arrayList5;
                            view6 = view6;
                            c1199a3 = c1199a2;
                            arrayList14 = arrayList22;
                            arrayList20 = arrayList24;
                            bVar7 = bVar10;
                            obj3 = obj5;
                        }
                        arrayList5 = arrayList19;
                        if (bVar9.f31520a == AbstractC9015d0.b.EnumC26089b.VISIBLE) {
                            arrayList21.addAll(arrayList23);
                            if (z15) {
                                abstractC9006Y3.mo12285n(objMo12279f, rect4);
                            }
                            view = view14;
                        } else {
                            view = view14;
                            abstractC9006Y3.mo12284m(view, objMo12279f);
                        }
                        linkedHashMap.put(bVar9, Boolean.TRUE);
                        if (cVar3.f31547d) {
                            objMo12281j = abstractC9006Y3.mo12281j(objMo12281j, objMo12279f);
                        } else {
                            objMo12281j2 = abstractC9006Y3.mo12281j(objMo12281j2, objMo12279f);
                        }
                        view14 = view;
                        arrayList19 = arrayList5;
                        view6 = view6;
                        c1199a3 = c1199a2;
                        arrayList14 = arrayList22;
                        arrayList20 = arrayList24;
                        bVar7 = bVar10;
                        obj3 = obj5;
                    } else if (!z16) {
                        linkedHashMap.put(bVar9, Boolean.FALSE);
                        cVar3.m12327a();
                    }
                }
                c1199a3 = c1199a2;
            }
            C1199a c1199a6 = c1199a3;
            Object obj6 = obj3;
            ArrayList<View> arrayList26 = arrayList14;
            ArrayList<View> arrayList27 = arrayList20;
            AbstractC9015d0.b bVar11 = bVar7;
            arrayList3 = arrayList19;
            Object objMo12280i = abstractC9006Y3.mo12280i(objMo12281j, objMo12281j2, obj6);
            if (objMo12280i != null) {
                ArrayList<c> arrayList28 = new ArrayList();
                for (Object obj7 : arrayList18) {
                    if (!((c) obj7).m12328b()) {
                        arrayList28.add(obj7);
                    }
                }
                for (c cVar4 : arrayList28) {
                    Object obj8 = cVar4.f31546c;
                    AbstractC9015d0.b bVar12 = cVar4.f31544a;
                    AbstractC9015d0.b bVar13 = bVar11;
                    boolean z17 = obj6 != null && (bVar12 == bVar5 || bVar12 == bVar13);
                    if (obj8 != null || z17) {
                        WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
                        if (viewGroup.isLaidOut()) {
                            abstractC9006Y3.mo12286o(objMo12280i, cVar4.f31545b, new RunnableC0520e(cVar4, 3, bVar12));
                        } else {
                            if (AbstractC8989G.m12151M(i14)) {
                                Objects.toString(viewGroup);
                                Objects.toString(bVar12);
                            }
                            cVar4.m12327a();
                        }
                    }
                    bVar11 = bVar13;
                }
                bVar = bVar11;
                WeakHashMap<View, C24873Q> weakHashMap4 = C24861E.f84630a;
                if (viewGroup.isLaidOut()) {
                    C9001T.m12273c(4, arrayList21);
                    ArrayList arrayList29 = new ArrayList();
                    int size5 = arrayList27.size();
                    int i21 = 0;
                    while (i21 < size5) {
                        ArrayList<View> arrayList30 = arrayList27;
                        View view16 = arrayList30.get(i21);
                        WeakHashMap<View, C24873Q> weakHashMap5 = C24861E.f84630a;
                        arrayList29.add(C24861E.d.m30936e(view16));
                        C24861E.d.m30945n(view16, null);
                        i21++;
                        arrayList27 = arrayList30;
                    }
                    ArrayList<View> arrayList31 = arrayList27;
                    if (AbstractC8989G.m12151M(i14)) {
                        for (View sharedElementFirstOutViews : arrayList26) {
                            C19981l.m26524f(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                            View view17 = sharedElementFirstOutViews;
                            view17.toString();
                            C24861E.d.m30936e(view17);
                        }
                        for (View sharedElementLastInViews : arrayList31) {
                            C19981l.m26524f(sharedElementLastInViews, "sharedElementLastInViews");
                            View view18 = sharedElementLastInViews;
                            view18.toString();
                            C24861E.d.m30936e(view18);
                        }
                    }
                    abstractC9006Y3.mo12277c(viewGroup, objMo12280i);
                    int size6 = arrayList31.size();
                    ArrayList arrayList32 = new ArrayList();
                    int i22 = 0;
                    while (i22 < size6) {
                        ArrayList<View> arrayList33 = arrayList26;
                        View view19 = arrayList33.get(i22);
                        WeakHashMap<View, C24873Q> weakHashMap6 = C24861E.f84630a;
                        String strM30936e = C24861E.d.m30936e(view19);
                        arrayList32.add(strM30936e);
                        if (strM30936e == null) {
                            i11 = size6;
                            arrayList4 = arrayList32;
                            i10 = i22;
                            c1199a = c1199a6;
                        } else {
                            arrayList4 = arrayList32;
                            C24861E.d.m30945n(view19, null);
                            c1199a = c1199a6;
                            String str8 = (String) c1199a.get(strM30936e);
                            i10 = i22;
                            int i23 = 0;
                            while (true) {
                                i11 = size6;
                                if (i23 >= size6) {
                                    break;
                                }
                                if (str8.equals(arrayList29.get(i23))) {
                                    C24861E.d.m30945n(arrayList31.get(i23), strM30936e);
                                    break;
                                } else {
                                    i23++;
                                    size6 = i11;
                                }
                            }
                        }
                        i22 = i10 + 1;
                        arrayList26 = arrayList33;
                        c1199a6 = c1199a;
                        size6 = i11;
                        arrayList32 = arrayList4;
                    }
                    ArrayList<View> arrayList34 = arrayList26;
                    ViewTreeObserverOnPreDrawListenerC24898t.m31047a(viewGroup, new RunnableC9005X(size6, arrayList31, arrayList29, arrayList34, arrayList32));
                    z11 = false;
                    C9001T.m12273c(0, arrayList21);
                    abstractC9006Y3.mo12288q(obj6, arrayList34, arrayList31);
                }
                zContainsValue = linkedHashMap.containsValue(Boolean.TRUE);
                context = viewGroup.getContext();
                arrayList9 = new ArrayList();
                z12 = z11;
                for (a aVar3 : arrayList2) {
                    if (aVar3.m12328b()) {
                        aVar3.m12327a();
                    } else {
                        C19981l.m26524f(context, "context");
                        aVarM12326c2 = aVar3.m12326c(context);
                        if (aVarM12326c2 == null) {
                            aVar3.m12327a();
                        } else {
                            animator = aVarM12326c2.f31614b;
                            if (animator == null) {
                                arrayList9.add(aVar3);
                            } else {
                                bVar3 = aVar3.f31544a;
                                zM26521c = C19981l.m26521c(linkedHashMap.get(bVar3), Boolean.TRUE);
                                componentCallbacksC9028o2 = bVar3.f31522c;
                                if (zM26521c) {
                                    if (AbstractC8989G.m12151M(i14)) {
                                        Objects.toString(componentCallbacksC9028o2);
                                    }
                                    aVar3.m12327a();
                                    z12 = z12;
                                } else {
                                    if (bVar3.f31520a == AbstractC9015d0.b.EnumC26089b.GONE) {
                                        z14 = true;
                                    } else {
                                        z14 = z11;
                                    }
                                    if (z14) {
                                        arrayList3.remove(bVar3);
                                    }
                                    View view20 = componentCallbacksC9028o2.mView;
                                    viewGroup.startViewTransition(view20);
                                    animator.addListener(new C9024k(this, view20, z14, bVar3, aVar3));
                                    animator.setTarget(view20);
                                    animator.start();
                                    if (AbstractC8989G.m12151M(i14)) {
                                        bVar3.toString();
                                    }
                                    aVar3.f31545b.m29231a(new C9016e(animator, bVar3));
                                    z12 = true;
                                    z11 = false;
                                }
                            }
                        }
                    }
                    z12 = z12;
                }
                z13 = z12;
                for (a aVar4 : arrayList9) {
                    bVar2 = aVar4.f31544a;
                    componentCallbacksC9028o = bVar2.f31522c;
                    if (zContainsValue) {
                        if (AbstractC8989G.m12151M(i14)) {
                            Objects.toString(componentCallbacksC9028o);
                        }
                        aVar4.m12327a();
                    } else if (z13) {
                        if (AbstractC8989G.m12151M(i14)) {
                            Objects.toString(componentCallbacksC9028o);
                        }
                        aVar4.m12327a();
                    } else {
                        view3 = componentCallbacksC9028o.mView;
                        C19981l.m26524f(context, "context");
                        aVarM12326c = aVar4.m12326c(context);
                        if (aVarM12326c != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        animation = aVarM12326c.f31613a;
                        if (animation != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if (bVar2.f31520a != AbstractC9015d0.b.EnumC26089b.REMOVED) {
                            view3.startAnimation(animation);
                            aVar4.m12327a();
                        } else {
                            viewGroup.startViewTransition(view3);
                            C9034u.b bVar14 = new C9034u.b(animation, viewGroup, view3);
                            bVar14.setAnimationListener(new AnimationAnimationListenerC9026m(view3, aVar4, this, bVar2));
                            view3.startAnimation(bVar14);
                            if (AbstractC8989G.m12151M(i14)) {
                                bVar2.toString();
                            }
                        }
                        aVar4.f31545b.m29231a(new C9018f(view3, aVar4, this, bVar2));
                    }
                }
                for (AbstractC9015d0.b bVar15 : arrayList3) {
                    View view21 = bVar15.f31522c.mView;
                    AbstractC9015d0.b.EnumC26089b enumC26089b3 = bVar15.f31520a;
                    C19981l.m26524f(view21, "view");
                    enumC26089b3.m12321a(view21);
                }
                arrayList3.clear();
                if (AbstractC8989G.m12151M(i14)) {
                    Objects.toString(bVar5);
                    Objects.toString(bVar);
                }
            }
            bVar = bVar11;
        }
        z11 = false;
        zContainsValue = linkedHashMap.containsValue(Boolean.TRUE);
        context = viewGroup.getContext();
        arrayList9 = new ArrayList();
        z12 = z11;
        while (r15.hasNext()) {
            if (aVar3.m12328b()) {
                aVar3.m12327a();
            } else {
                C19981l.m26524f(context, "context");
                aVarM12326c2 = aVar3.m12326c(context);
                if (aVarM12326c2 == null) {
                    aVar3.m12327a();
                } else {
                    animator = aVarM12326c2.f31614b;
                    if (animator == null) {
                        arrayList9.add(aVar3);
                    } else {
                        bVar3 = aVar3.f31544a;
                        zM26521c = C19981l.m26521c(linkedHashMap.get(bVar3), Boolean.TRUE);
                        componentCallbacksC9028o2 = bVar3.f31522c;
                        if (zM26521c) {
                            if (AbstractC8989G.m12151M(i14)) {
                                Objects.toString(componentCallbacksC9028o2);
                            }
                            aVar3.m12327a();
                            z12 = z12;
                        } else {
                            if (bVar3.f31520a == AbstractC9015d0.b.EnumC26089b.GONE) {
                                z14 = true;
                            } else {
                                z14 = z11;
                            }
                            if (z14) {
                                arrayList3.remove(bVar3);
                            }
                            View view22 = componentCallbacksC9028o2.mView;
                            viewGroup.startViewTransition(view22);
                            animator.addListener(new C9024k(this, view22, z14, bVar3, aVar3));
                            animator.setTarget(view22);
                            animator.start();
                            if (AbstractC8989G.m12151M(i14)) {
                                bVar3.toString();
                            }
                            aVar3.f31545b.m29231a(new C9016e(animator, bVar3));
                            z12 = true;
                            z11 = false;
                        }
                    }
                }
            }
            z12 = z12;
        }
        z13 = z12;
        while (r3.hasNext()) {
            bVar2 = aVar4.f31544a;
            componentCallbacksC9028o = bVar2.f31522c;
            if (zContainsValue) {
                if (AbstractC8989G.m12151M(i14)) {
                    Objects.toString(componentCallbacksC9028o);
                }
                aVar4.m12327a();
            } else if (z13) {
                if (AbstractC8989G.m12151M(i14)) {
                    Objects.toString(componentCallbacksC9028o);
                }
                aVar4.m12327a();
            } else {
                view3 = componentCallbacksC9028o.mView;
                C19981l.m26524f(context, "context");
                aVarM12326c = aVar4.m12326c(context);
                if (aVarM12326c != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                animation = aVarM12326c.f31613a;
                if (animation != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (bVar2.f31520a != AbstractC9015d0.b.EnumC26089b.REMOVED) {
                    view3.startAnimation(animation);
                    aVar4.m12327a();
                } else {
                    viewGroup.startViewTransition(view3);
                    C9034u.b bVar16 = new C9034u.b(animation, viewGroup, view3);
                    bVar16.setAnimationListener(new AnimationAnimationListenerC9026m(view3, aVar4, this, bVar2));
                    view3.startAnimation(bVar16);
                    if (AbstractC8989G.m12151M(i14)) {
                        bVar2.toString();
                    }
                }
                aVar4.f31545b.m29231a(new C9018f(view3, aVar4, this, bVar2));
            }
        }
        while (r0.hasNext()) {
            View view23 = bVar15.f31522c.mView;
            AbstractC9015d0.b.EnumC26089b enumC26089b4 = bVar15.f31520a;
            C19981l.m26524f(view23, "view");
            enumC26089b4.m12321a(view23);
        }
        arrayList3.clear();
        if (AbstractC8989G.m12151M(i14)) {
            Objects.toString(bVar5);
            Objects.toString(bVar);
        }
    }
}
