package androidx.fragment.app;

import C3.RunnableC0985c;
import C3.RunnableC0987e;
import F.C1093a;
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
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Pair;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: renamed from: androidx.fragment.app.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2861i extends d0 {

    /* JADX INFO: renamed from: androidx.fragment.app.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f31079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f31080d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C2872u.a f31081e;

        public a(d0.b bVar, p352r2.d dVar, boolean z10) {
            super(bVar, dVar);
            this.f31079c = z10;
        }

        /* JADX WARN: Code duplicated, block: B:74:0x00f5 A[Catch: RuntimeException -> 0x00fb, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00fb, blocks: (B:72:0x00ef, B:74:0x00f5), top: B:85:0x00ef }] */
        public final C2872u.a c(Context context) {
            int enterAnim;
            C2872u.a aVar;
            Animator animatorLoadAnimator;
            int iA;
            if (this.f31080d) {
                return this.f31081e;
            }
            d0.b bVar = this.f31082a;
            boolean z10 = bVar.f31058a == d0.b.EnumC0356b.VISIBLE;
            ComponentCallbacksC2867o componentCallbacksC2867o = bVar.f31060c;
            int nextTransition = componentCallbacksC2867o.getNextTransition();
            if (this.f31079c) {
                enterAnim = z10 ? componentCallbacksC2867o.getPopEnterAnim() : componentCallbacksC2867o.getPopExitAnim();
            } else {
                enterAnim = z10 ? componentCallbacksC2867o.getEnterAnim() : componentCallbacksC2867o.getExitAnim();
            }
            componentCallbacksC2867o.setAnimations(0, 0, 0, 0);
            ViewGroup viewGroup = componentCallbacksC2867o.mContainer;
            C2872u.a aVar2 = null;
            if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                componentCallbacksC2867o.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
            }
            ViewGroup viewGroup2 = componentCallbacksC2867o.mContainer;
            if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
                Animation animationOnCreateAnimation = componentCallbacksC2867o.onCreateAnimation(nextTransition, z10, enterAnim);
                if (animationOnCreateAnimation != null) {
                    aVar2 = new C2872u.a(animationOnCreateAnimation);
                } else {
                    Animator animatorOnCreateAnimator = componentCallbacksC2867o.onCreateAnimator(nextTransition, z10, enterAnim);
                    if (animatorOnCreateAnimator != null) {
                        aVar2 = new C2872u.a(animatorOnCreateAnimator);
                    } else {
                        if (enterAnim == 0 && nextTransition != 0) {
                            if (nextTransition == 4097) {
                                iA = z10 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                            } else if (nextTransition == 8194) {
                                iA = z10 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                            } else if (nextTransition == 8197) {
                                iA = z10 ? C2872u.a(context, android.R.attr.activityCloseEnterAnimation) : C2872u.a(context, android.R.attr.activityCloseExitAnimation);
                            } else if (nextTransition == 4099) {
                                iA = z10 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                            } else if (nextTransition != 4100) {
                                iA = -1;
                            } else {
                                iA = z10 ? C2872u.a(context, android.R.attr.activityOpenEnterAnimation) : C2872u.a(context, android.R.attr.activityOpenExitAnimation);
                            }
                            enterAnim = iA;
                        }
                        if (enterAnim != 0) {
                            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                            if (zEquals) {
                                try {
                                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation != null) {
                                        aVar = new C2872u.a(animationLoadAnimation);
                                        aVar2 = aVar;
                                    }
                                } catch (Resources.NotFoundException e10) {
                                    throw e10;
                                } catch (RuntimeException unused) {
                                    try {
                                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                        if (animatorLoadAnimator != null) {
                                            aVar = new C2872u.a(animatorLoadAnimator);
                                            aVar2 = aVar;
                                        }
                                    } catch (RuntimeException e11) {
                                        if (zEquals) {
                                            throw e11;
                                        }
                                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                        if (animationLoadAnimation2 != null) {
                                            aVar2 = new C2872u.a(animationLoadAnimation2);
                                        }
                                    }
                                }
                            } else {
                                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                if (animatorLoadAnimator != null) {
                                    aVar = new C2872u.a(animatorLoadAnimator);
                                    aVar2 = aVar;
                                }
                            }
                        }
                    }
                }
            }
            this.f31081e = aVar2;
            this.f31080d = true;
            return aVar2;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d0.b f31082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p352r2.d f31083b;

        public b(d0.b bVar, p352r2.d dVar) {
            this.f31082a = bVar;
            this.f31083b = dVar;
        }

        public final void a() {
            d0.b bVar = this.f31082a;
            p352r2.d dVar = this.f31083b;
            LinkedHashSet linkedHashSet = bVar.f31062e;
            if (linkedHashSet.remove(dVar) && linkedHashSet.isEmpty()) {
                bVar.b();
            }
        }

        public final boolean b() {
            d0.b.EnumC0356b.a aVar = d0.b.EnumC0356b.Companion;
            d0.b bVar = this.f31082a;
            View view = bVar.f31060c.mView;
            kotlin.jvm.internal.l.f(view, "operation.fragment.mView");
            aVar.getClass();
            d0.b.EnumC0356b enumC0356bA = d0.b.EnumC0356b.a.a(view);
            d0.b.EnumC0356b enumC0356b = bVar.f31058a;
            if (enumC0356bA == enumC0356b) {
                return true;
            }
            d0.b.EnumC0356b enumC0356b2 = d0.b.EnumC0356b.VISIBLE;
            return (enumC0356bA == enumC0356b2 || enumC0356b == enumC0356b2) ? false : true;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f31084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f31085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f31086e;

        public c(d0.b bVar, p352r2.d dVar, boolean z10, boolean z11) {
            super(bVar, dVar);
            d0.b.EnumC0356b enumC0356b = bVar.f31058a;
            d0.b.EnumC0356b enumC0356b2 = d0.b.EnumC0356b.VISIBLE;
            ComponentCallbacksC2867o componentCallbacksC2867o = bVar.f31060c;
            this.f31084c = enumC0356b == enumC0356b2 ? z10 ? componentCallbacksC2867o.getReenterTransition() : componentCallbacksC2867o.getEnterTransition() : z10 ? componentCallbacksC2867o.getReturnTransition() : componentCallbacksC2867o.getExitTransition();
            this.f31085d = bVar.f31058a == enumC0356b2 ? z10 ? componentCallbacksC2867o.getAllowReturnTransitionOverlap() : componentCallbacksC2867o.getAllowEnterTransitionOverlap() : true;
            this.f31086e = z11 ? z10 ? componentCallbacksC2867o.getSharedElementReturnTransition() : componentCallbacksC2867o.getSharedElementEnterTransition() : null;
        }

        public final Y c() {
            Object obj = this.f31084c;
            Y yD = d(obj);
            Object obj2 = this.f31086e;
            Y yD2 = d(obj2);
            if (yD == null || yD2 == null || yD == yD2) {
                return yD == null ? yD2 : yD;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f31082a.f31060c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
        }

        public final Y d(Object obj) {
            if (obj == null) {
                return null;
            }
            U u9 = T.f31004a;
            if (u9 != null && (obj instanceof Transition)) {
                return u9;
            }
            Y y10 = T.f31005b;
            if (y10 != null && y10.e(obj)) {
                return y10;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f31082a.f31060c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    public static void i(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i10 = p468x2.G.f82793a;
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
                i(childAt, arrayList);
            }
        }
    }

    public static void j(C1093a c1093a, View view) {
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        String strE = x2.E.d.e(view);
        if (strE != null) {
            c1093a.put(strE, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    j(c1093a, childAt);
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
    @Override // androidx.fragment.app.d0
    public final void b(ArrayList arrayList, final boolean z10) {
        String str;
        Object next;
        Object objPrevious;
        ArrayList<a> arrayList2;
        LinkedHashMap linkedHashMap;
        ArrayList<d0.b> arrayList3;
        d0.b bVar;
        boolean z11;
        ArrayList arrayList4;
        C1093a c1093a;
        int i10;
        int i11;
        C1093a c1093a2;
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
        d0.b bVar2;
        ComponentCallbacksC2867o componentCallbacksC2867o;
        View view3;
        C2872u.a aVarC;
        Animation animation;
        C2872u.a aVarC2;
        Animator animator;
        d0.b bVar3;
        boolean zC;
        ComponentCallbacksC2867o componentCallbacksC2867o2;
        boolean z14;
        Iterator it = arrayList.iterator();
        while (true) {
            str = "operation.fragment.mView";
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d0.b bVar4 = (d0.b) next;
            d0.b.EnumC0356b.a aVar = d0.b.EnumC0356b.Companion;
            View view4 = bVar4.f31060c.mView;
            kotlin.jvm.internal.l.f(view4, "operation.fragment.mView");
            aVar.getClass();
            d0.b.EnumC0356b enumC0356bA = d0.b.EnumC0356b.a.a(view4);
            d0.b.EnumC0356b enumC0356b = d0.b.EnumC0356b.VISIBLE;
            if (enumC0356bA == enumC0356b && bVar4.f31058a != enumC0356b) {
                break;
            }
        }
        final d0.b bVar5 = (d0.b) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            d0.b bVar6 = (d0.b) objPrevious;
            d0.b.EnumC0356b.a aVar2 = d0.b.EnumC0356b.Companion;
            View view5 = bVar6.f31060c.mView;
            kotlin.jvm.internal.l.f(view5, "operation.fragment.mView");
            aVar2.getClass();
            d0.b.EnumC0356b enumC0356bA2 = d0.b.EnumC0356b.a.a(view5);
            d0.b.EnumC0356b enumC0356b2 = d0.b.EnumC0356b.VISIBLE;
            if (enumC0356bA2 != enumC0356b2 && bVar6.f31058a == enumC0356b2) {
                break;
            }
        }
        final d0.b bVar7 = (d0.b) objPrevious;
        int i13 = 2;
        if (G.M(2)) {
            Objects.toString(bVar5);
            Objects.toString(bVar7);
        }
        ArrayList arrayList10 = new ArrayList();
        ArrayList<c> arrayList11 = new ArrayList();
        final ArrayList arrayListO0 = p042bi.v.O0(arrayList);
        ComponentCallbacksC2867o componentCallbacksC2867o3 = ((d0.b) p042bi.v.l0(arrayList)).f31060c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ComponentCallbacksC2867o.k kVar = ((d0.b) it2.next()).f31060c.mAnimationInfo;
            ComponentCallbacksC2867o.k kVar2 = componentCallbacksC2867o3.mAnimationInfo;
            kVar.f31117b = kVar2.f31117b;
            kVar.f31118c = kVar2.f31118c;
            kVar.f31119d = kVar2.f31119d;
            kVar.f31120e = kVar2.f31120e;
            i13 = i13;
        }
        int i14 = i13;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            final d0.b bVar8 = (d0.b) it3.next();
            p352r2.d dVar = new p352r2.d();
            bVar8.d();
            LinkedHashSet linkedHashSet = bVar8.f31062e;
            linkedHashSet.add(dVar);
            arrayList10.add(new a(bVar8, dVar, z10));
            p352r2.d dVar2 = new p352r2.d();
            bVar8.d();
            linkedHashSet.add(dVar2);
            arrayList11.add(new c(bVar8, dVar2, z10, !z10 ? bVar8 != bVar7 : bVar8 != bVar5));
            bVar8.f31061d.add(new Runnable() { // from class: androidx.fragment.app.d
                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList arrayList12 = arrayListO0;
                    d0.b bVar9 = bVar8;
                    C2861i this$0 = this;
                    kotlin.jvm.internal.l.g(this$0, "this$0");
                    if (arrayList12.contains(bVar9)) {
                        arrayList12.remove(bVar9);
                        View view6 = bVar9.f31060c.mView;
                        d0.b.EnumC0356b enumC0356b3 = bVar9.f31058a;
                        kotlin.jvm.internal.l.f(view6, "view");
                        enumC0356b3.a(view6);
                    }
                }
            });
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList12 = new ArrayList();
        for (Object obj : arrayList11) {
            if (!((c) obj).b()) {
                arrayList12.add(obj);
            }
        }
        ArrayList<c> arrayList13 = new ArrayList();
        for (Object obj2 : arrayList12) {
            if (((c) obj2).c() != null) {
                arrayList13.add(obj2);
            }
        }
        Y y10 = null;
        for (c cVar : arrayList13) {
            Y yC = cVar.c();
            if (y10 != null && yC != y10) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + cVar.f31082a.f31060c + " returned Transition " + cVar.f31084c + " which uses a different Transition type than other Fragments.").toString());
            }
            y10 = yC;
        }
        ViewGroup viewGroup = this.f31052a;
        if (y10 == null) {
            for (c cVar2 : arrayList11) {
                linkedHashMap3.put(cVar2.f31082a, Boolean.FALSE);
                cVar2.a();
            }
            arrayList2 = arrayList10;
            linkedHashMap = linkedHashMap3;
            bVar = bVar7;
            arrayList3 = arrayListO0;
        } else {
            View view6 = new View(viewGroup.getContext());
            Rect rect2 = new Rect();
            ArrayList<View> arrayList14 = new ArrayList<>();
            ArrayList<View> arrayList15 = new ArrayList<>();
            C1093a c1093a3 = new C1093a();
            Iterator it4 = arrayList11.iterator();
            arrayList2 = arrayList10;
            View view7 = null;
            Object obj3 = null;
            boolean z15 = false;
            while (it4.hasNext()) {
                arrayList11 = arrayList11;
                Object obj4 = ((c) it4.next()).f31086e;
                if (obj4 == null || bVar5 == null || bVar7 == null) {
                    str2 = str;
                    arrayList6 = arrayListO0;
                    linkedHashMap2 = linkedHashMap3;
                    arrayList7 = arrayList15;
                    rect = rect2;
                    y10 = y10;
                    view7 = view7;
                    arrayListO0 = arrayList6;
                    rect2 = rect;
                    arrayList15 = arrayList7;
                    linkedHashMap3 = linkedHashMap2;
                    str = str2;
                } else {
                    Object objR = y10.r(y10.f(obj4));
                    ComponentCallbacksC2867o componentCallbacksC2867o4 = bVar7.f31060c;
                    View view8 = view7;
                    ArrayList<String> sharedElementSourceNames = componentCallbacksC2867o4.getSharedElementSourceNames();
                    arrayList6 = arrayListO0;
                    kotlin.jvm.internal.l.f(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ComponentCallbacksC2867o componentCallbacksC2867o5 = bVar5.f31060c;
                    str2 = str;
                    ArrayList<String> sharedElementSourceNames2 = componentCallbacksC2867o5.getSharedElementSourceNames();
                    LinkedHashMap linkedHashMap4 = linkedHashMap3;
                    kotlin.jvm.internal.l.f(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames = componentCallbacksC2867o5.getSharedElementTargetNames();
                    View view9 = view6;
                    kotlin.jvm.internal.l.f(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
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
                    ArrayList<String> sharedElementTargetNames2 = componentCallbacksC2867o4.getSharedElementTargetNames();
                    kotlin.jvm.internal.l.f(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                    Pair pair = !z10 ? new Pair(componentCallbacksC2867o5.getExitTransitionCallback(), componentCallbacksC2867o4.getEnterTransitionCallback()) : new Pair(componentCallbacksC2867o5.getEnterTransitionCallback(), componentCallbacksC2867o4.getExitTransitionCallback());
                    p215k2.w wVar = (p215k2.w) pair.component1();
                    p215k2.w wVar2 = (p215k2.w) pair.component2();
                    int size2 = sharedElementSourceNames.size();
                    int i17 = 0;
                    while (i17 < size2) {
                        c1093a3.put(sharedElementSourceNames.get(i17), sharedElementTargetNames2.get(i17));
                        i17++;
                        wVar2 = wVar2;
                    }
                    p215k2.w wVar3 = wVar2;
                    if (G.M(i14)) {
                        for (String str3 : sharedElementTargetNames2) {
                        }
                        for (String str4 : sharedElementSourceNames) {
                        }
                    }
                    C1093a c1093a4 = new C1093a();
                    View view10 = componentCallbacksC2867o5.mView;
                    kotlin.jvm.internal.l.f(view10, "firstOut.fragment.mView");
                    j(c1093a4, view10);
                    c1093a4.p(sharedElementSourceNames);
                    if (wVar != null) {
                        if (G.M(i14)) {
                            bVar5.toString();
                        }
                        int size3 = sharedElementSourceNames.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i18 = size3 - 1;
                                String str5 = sharedElementSourceNames.get(size3);
                                View view11 = (View) c1093a4.get(str5);
                                if (view11 == null) {
                                    c1093a3.remove(str5);
                                    i12 = i18;
                                } else {
                                    WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
                                    i12 = i18;
                                    if (!kotlin.jvm.internal.l.c(str5, x2.E.d.e(view11))) {
                                        c1093a3.put(x2.E.d.e(view11), (String) c1093a3.remove(str5));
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
                        c1093a3.p(c1093a4.keySet());
                    }
                    final C1093a c1093a5 = new C1093a();
                    View view12 = componentCallbacksC2867o4.mView;
                    ArrayList<View> arrayList17 = arrayList15;
                    kotlin.jvm.internal.l.f(view12, "lastIn.fragment.mView");
                    j(c1093a5, view12);
                    c1093a5.p(sharedElementTargetNames2);
                    c1093a5.p(c1093a3.values());
                    if (wVar3 != null) {
                        if (G.M(i14)) {
                            bVar7.toString();
                        }
                        int size4 = sharedElementTargetNames2.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i19 = size4 - 1;
                                String name = sharedElementTargetNames2.get(size4);
                                View view13 = (View) c1093a5.get(name);
                                if (view13 == null) {
                                    kotlin.jvm.internal.l.f(name, "name");
                                    String strB = T.b(c1093a3, name);
                                    if (strB != null) {
                                        c1093a3.remove(strB);
                                    }
                                    arrayList8 = sharedElementTargetNames2;
                                } else {
                                    WeakHashMap<View, p468x2.Q> weakHashMap2 = p468x2.E.f82782a;
                                    arrayList8 = sharedElementTargetNames2;
                                    if (!kotlin.jvm.internal.l.c(name, x2.E.d.e(view13))) {
                                        kotlin.jvm.internal.l.f(name, "name");
                                        String strB2 = T.b(c1093a3, name);
                                        if (strB2 != null) {
                                            c1093a3.put(strB2, x2.E.d.e(view13));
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
                        U u9 = T.f31004a;
                        for (int i20 = c1093a3.f3590c - 1; -1 < i20; i20--) {
                            if (!c1093a5.containsKey((String) c1093a3.l(i20))) {
                                c1093a3.j(i20);
                            }
                        }
                    }
                    p042bi.s.H(c1093a4.entrySet(), new C2862j(c1093a3.keySet()), false);
                    p042bi.s.H(c1093a5.entrySet(), new C2862j(c1093a3.values()), false);
                    if (c1093a3.isEmpty()) {
                        arrayList14.clear();
                        arrayList17.clear();
                        arrayList15 = arrayList17;
                        arrayList11 = arrayList11;
                        view7 = view8;
                        arrayListO0 = arrayList6;
                        str = str2;
                        linkedHashMap3 = linkedHashMap4;
                        view6 = view9;
                        rect2 = rect3;
                        obj3 = null;
                    } else {
                        T.a(componentCallbacksC2867o4, componentCallbacksC2867o5, z10, c1093a4);
                        ViewTreeObserverOnPreDrawListenerC6775t.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.g
                            @Override // java.lang.Runnable
                            public final void run() {
                                C1093a c1093a6 = c1093a5;
                                d0.b bVar9 = bVar7;
                                d0.b bVar10 = bVar5;
                                T.a(bVar9.f31060c, bVar10.f31060c, z10, c1093a6);
                            }
                        });
                        arrayList14.addAll(c1093a4.values());
                        if (sharedElementSourceNames.isEmpty()) {
                            view7 = view8;
                        } else {
                            view7 = (View) c1093a4.get(sharedElementSourceNames.get(0));
                            y10.m(view7, objR);
                        }
                        arrayList7 = arrayList17;
                        arrayList7.addAll(c1093a5.values());
                        if (arrayList8.isEmpty() || (view2 = (View) c1093a5.get(arrayList8.get(0))) == null) {
                            rect = rect3;
                        } else {
                            rect = rect3;
                            ViewTreeObserverOnPreDrawListenerC6775t.a(viewGroup, new RunnableC0985c(y10, view2, rect));
                            z15 = true;
                        }
                        view6 = view9;
                        y10.p(objR, view6, arrayList14);
                        Y y11 = y10;
                        y11.l(objR, null, null, objR, arrayList7);
                        Boolean bool = Boolean.TRUE;
                        linkedHashMap2 = linkedHashMap4;
                        linkedHashMap2.put(bVar5, bool);
                        linkedHashMap2.put(bVar7, bool);
                        y10 = y11;
                        obj3 = objR;
                        arrayListO0 = arrayList6;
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
            ArrayList arrayList19 = arrayListO0;
            linkedHashMap = linkedHashMap3;
            ArrayList<View> arrayList20 = arrayList15;
            Rect rect4 = rect2;
            Y y12 = y10;
            ArrayList arrayList21 = new ArrayList();
            Iterator it5 = arrayList18.iterator();
            Object objJ = null;
            Object objJ2 = null;
            while (it5.hasNext()) {
                c cVar3 = (c) it5.next();
                boolean zB = cVar3.b();
                it5 = it5;
                d0.b bVar9 = cVar3.f31082a;
                if (zB) {
                    c1093a2 = c1093a3;
                    linkedHashMap.put(bVar9, Boolean.FALSE);
                    cVar3.a();
                } else {
                    c1093a2 = c1093a3;
                    Object objF = y12.f(cVar3.f31084c);
                    boolean z16 = obj3 != null && (bVar9 == bVar5 || bVar9 == bVar7);
                    if (objF != null) {
                        ArrayList<View> arrayList22 = arrayList14;
                        final ArrayList<View> arrayList23 = new ArrayList<>();
                        ArrayList<View> arrayList24 = arrayList20;
                        ComponentCallbacksC2867o componentCallbacksC2867o6 = bVar9.f31060c;
                        d0.b bVar10 = bVar7;
                        View view15 = componentCallbacksC2867o6.mView;
                        Object obj5 = obj3;
                        String str7 = str6;
                        kotlin.jvm.internal.l.f(view15, str7);
                        i(view15, arrayList23);
                        if (z16) {
                            if (bVar9 == bVar5) {
                                arrayList23.removeAll(p042bi.v.R0(arrayList22));
                            } else {
                                arrayList23.removeAll(p042bi.v.R0(arrayList24));
                            }
                        }
                        if (arrayList23.isEmpty()) {
                            y12.a(view6, objF);
                            str6 = str7;
                        } else {
                            y12.b(objF, arrayList23);
                            y12.l(objF, objF, arrayList23, null, null);
                            str6 = str7;
                            if (bVar9.f31058a == d0.b.EnumC0356b.GONE) {
                                arrayList5 = arrayList19;
                                arrayList5.remove(bVar9);
                                ArrayList<View> arrayList25 = new ArrayList<>(arrayList23);
                                arrayList25.remove(componentCallbacksC2867o6.mView);
                                y12.k(objF, componentCallbacksC2867o6.mView, arrayList25);
                                ViewTreeObserverOnPreDrawListenerC6775t.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.h
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        T.c(4, arrayList23);
                                    }
                                });
                            }
                            if (bVar9.f31058a == d0.b.EnumC0356b.VISIBLE) {
                                arrayList21.addAll(arrayList23);
                                if (z15) {
                                    y12.n(objF, rect4);
                                }
                                view = view14;
                            } else {
                                view = view14;
                                y12.m(view, objF);
                            }
                            linkedHashMap.put(bVar9, Boolean.TRUE);
                            if (cVar3.f31085d) {
                                objJ = y12.j(objJ, objF);
                            } else {
                                objJ2 = y12.j(objJ2, objF);
                            }
                            view14 = view;
                            arrayList19 = arrayList5;
                            view6 = view6;
                            c1093a3 = c1093a2;
                            arrayList14 = arrayList22;
                            arrayList20 = arrayList24;
                            bVar7 = bVar10;
                            obj3 = obj5;
                        }
                        arrayList5 = arrayList19;
                        if (bVar9.f31058a == d0.b.EnumC0356b.VISIBLE) {
                            arrayList21.addAll(arrayList23);
                            if (z15) {
                                y12.n(objF, rect4);
                            }
                            view = view14;
                        } else {
                            view = view14;
                            y12.m(view, objF);
                        }
                        linkedHashMap.put(bVar9, Boolean.TRUE);
                        if (cVar3.f31085d) {
                            objJ = y12.j(objJ, objF);
                        } else {
                            objJ2 = y12.j(objJ2, objF);
                        }
                        view14 = view;
                        arrayList19 = arrayList5;
                        view6 = view6;
                        c1093a3 = c1093a2;
                        arrayList14 = arrayList22;
                        arrayList20 = arrayList24;
                        bVar7 = bVar10;
                        obj3 = obj5;
                    } else if (!z16) {
                        linkedHashMap.put(bVar9, Boolean.FALSE);
                        cVar3.a();
                    }
                }
                c1093a3 = c1093a2;
            }
            C1093a c1093a6 = c1093a3;
            Object obj6 = obj3;
            ArrayList<View> arrayList26 = arrayList14;
            ArrayList<View> arrayList27 = arrayList20;
            d0.b bVar11 = bVar7;
            arrayList3 = arrayList19;
            Object objI = y12.i(objJ, objJ2, obj6);
            if (objI != null) {
                ArrayList<c> arrayList28 = new ArrayList();
                for (Object obj7 : arrayList18) {
                    if (!((c) obj7).b()) {
                        arrayList28.add(obj7);
                    }
                }
                for (c cVar4 : arrayList28) {
                    Object obj8 = cVar4.f31084c;
                    d0.b bVar12 = cVar4.f31082a;
                    d0.b bVar13 = bVar11;
                    boolean z17 = obj6 != null && (bVar12 == bVar5 || bVar12 == bVar13);
                    if (obj8 != null || z17) {
                        WeakHashMap<View, p468x2.Q> weakHashMap3 = p468x2.E.f82782a;
                        if (viewGroup.isLaidOut()) {
                            y12.o(objI, cVar4.f31083b, new RunnableC0987e(cVar4, 3, bVar12));
                        } else {
                            if (G.M(i14)) {
                                Objects.toString(viewGroup);
                                Objects.toString(bVar12);
                            }
                            cVar4.a();
                        }
                    }
                    bVar11 = bVar13;
                }
                bVar = bVar11;
                WeakHashMap<View, p468x2.Q> weakHashMap4 = p468x2.E.f82782a;
                if (viewGroup.isLaidOut()) {
                    T.c(4, arrayList21);
                    ArrayList arrayList29 = new ArrayList();
                    int size5 = arrayList27.size();
                    int i21 = 0;
                    while (i21 < size5) {
                        ArrayList<View> arrayList30 = arrayList27;
                        View view16 = arrayList30.get(i21);
                        WeakHashMap<View, p468x2.Q> weakHashMap5 = p468x2.E.f82782a;
                        arrayList29.add(x2.E.d.e(view16));
                        x2.E.d.n(view16, null);
                        i21++;
                        arrayList27 = arrayList30;
                    }
                    ArrayList<View> arrayList31 = arrayList27;
                    if (G.M(i14)) {
                        for (View sharedElementFirstOutViews : arrayList26) {
                            kotlin.jvm.internal.l.f(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                            View view17 = sharedElementFirstOutViews;
                            view17.toString();
                            x2.E.d.e(view17);
                        }
                        for (View sharedElementLastInViews : arrayList31) {
                            kotlin.jvm.internal.l.f(sharedElementLastInViews, "sharedElementLastInViews");
                            View view18 = sharedElementLastInViews;
                            view18.toString();
                            x2.E.d.e(view18);
                        }
                    }
                    y12.c(viewGroup, objI);
                    int size6 = arrayList31.size();
                    ArrayList arrayList32 = new ArrayList();
                    int i22 = 0;
                    while (i22 < size6) {
                        ArrayList<View> arrayList33 = arrayList26;
                        View view19 = arrayList33.get(i22);
                        WeakHashMap<View, p468x2.Q> weakHashMap6 = p468x2.E.f82782a;
                        String strE = x2.E.d.e(view19);
                        arrayList32.add(strE);
                        if (strE == null) {
                            i11 = size6;
                            arrayList4 = arrayList32;
                            i10 = i22;
                            c1093a = c1093a6;
                        } else {
                            arrayList4 = arrayList32;
                            x2.E.d.n(view19, null);
                            c1093a = c1093a6;
                            String str8 = (String) c1093a.get(strE);
                            i10 = i22;
                            int i23 = 0;
                            while (true) {
                                i11 = size6;
                                if (i23 >= size6) {
                                    break;
                                }
                                if (str8.equals(arrayList29.get(i23))) {
                                    x2.E.d.n(arrayList31.get(i23), strE);
                                    break;
                                } else {
                                    i23++;
                                    size6 = i11;
                                }
                            }
                        }
                        i22 = i10 + 1;
                        arrayList26 = arrayList33;
                        c1093a6 = c1093a;
                        size6 = i11;
                        arrayList32 = arrayList4;
                    }
                    ArrayList<View> arrayList34 = arrayList26;
                    ViewTreeObserverOnPreDrawListenerC6775t.a(viewGroup, new X(size6, arrayList31, arrayList29, arrayList34, arrayList32));
                    z11 = false;
                    T.c(0, arrayList21);
                    y12.q(obj6, arrayList34, arrayList31);
                }
                zContainsValue = linkedHashMap.containsValue(Boolean.TRUE);
                context = viewGroup.getContext();
                arrayList9 = new ArrayList();
                z12 = z11;
                for (a aVar3 : arrayList2) {
                    if (aVar3.b()) {
                        aVar3.a();
                    } else {
                        kotlin.jvm.internal.l.f(context, "context");
                        aVarC2 = aVar3.c(context);
                        if (aVarC2 == null) {
                            aVar3.a();
                        } else {
                            animator = aVarC2.f31151b;
                            if (animator == null) {
                                arrayList9.add(aVar3);
                            } else {
                                bVar3 = aVar3.f31082a;
                                zC = kotlin.jvm.internal.l.c(linkedHashMap.get(bVar3), Boolean.TRUE);
                                componentCallbacksC2867o2 = bVar3.f31060c;
                                if (zC) {
                                    if (G.M(i14)) {
                                        Objects.toString(componentCallbacksC2867o2);
                                    }
                                    aVar3.a();
                                    z12 = z12;
                                } else {
                                    if (bVar3.f31058a == d0.b.EnumC0356b.GONE) {
                                        z14 = true;
                                    } else {
                                        z14 = z11;
                                    }
                                    if (z14) {
                                        arrayList3.remove(bVar3);
                                    }
                                    View view20 = componentCallbacksC2867o2.mView;
                                    viewGroup.startViewTransition(view20);
                                    animator.addListener(new C2863k(this, view20, z14, bVar3, aVar3));
                                    animator.setTarget(view20);
                                    animator.start();
                                    if (G.M(i14)) {
                                        bVar3.toString();
                                    }
                                    aVar3.f31083b.a(new C2857e(animator, bVar3));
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
                    bVar2 = aVar4.f31082a;
                    componentCallbacksC2867o = bVar2.f31060c;
                    if (zContainsValue) {
                        if (G.M(i14)) {
                            Objects.toString(componentCallbacksC2867o);
                        }
                        aVar4.a();
                    } else if (z13) {
                        if (G.M(i14)) {
                            Objects.toString(componentCallbacksC2867o);
                        }
                        aVar4.a();
                    } else {
                        view3 = componentCallbacksC2867o.mView;
                        kotlin.jvm.internal.l.f(context, "context");
                        aVarC = aVar4.c(context);
                        if (aVarC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        animation = aVarC.f31150a;
                        if (animation != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if (bVar2.f31058a != d0.b.EnumC0356b.REMOVED) {
                            view3.startAnimation(animation);
                            aVar4.a();
                        } else {
                            viewGroup.startViewTransition(view3);
                            C2872u.b bVar14 = new C2872u.b(animation, viewGroup, view3);
                            bVar14.setAnimationListener(new AnimationAnimationListenerC2865m(view3, aVar4, this, bVar2));
                            view3.startAnimation(bVar14);
                            if (G.M(i14)) {
                                bVar2.toString();
                            }
                        }
                        aVar4.f31083b.a(new C2858f(view3, aVar4, this, bVar2));
                    }
                }
                for (d0.b bVar15 : arrayList3) {
                    View view21 = bVar15.f31060c.mView;
                    d0.b.EnumC0356b enumC0356b3 = bVar15.f31058a;
                    kotlin.jvm.internal.l.f(view21, "view");
                    enumC0356b3.a(view21);
                }
                arrayList3.clear();
                if (G.M(i14)) {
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
            if (aVar3.b()) {
                aVar3.a();
            } else {
                kotlin.jvm.internal.l.f(context, "context");
                aVarC2 = aVar3.c(context);
                if (aVarC2 == null) {
                    aVar3.a();
                } else {
                    animator = aVarC2.f31151b;
                    if (animator == null) {
                        arrayList9.add(aVar3);
                    } else {
                        bVar3 = aVar3.f31082a;
                        zC = kotlin.jvm.internal.l.c(linkedHashMap.get(bVar3), Boolean.TRUE);
                        componentCallbacksC2867o2 = bVar3.f31060c;
                        if (zC) {
                            if (G.M(i14)) {
                                Objects.toString(componentCallbacksC2867o2);
                            }
                            aVar3.a();
                            z12 = z12;
                        } else {
                            if (bVar3.f31058a == d0.b.EnumC0356b.GONE) {
                                z14 = true;
                            } else {
                                z14 = z11;
                            }
                            if (z14) {
                                arrayList3.remove(bVar3);
                            }
                            View view22 = componentCallbacksC2867o2.mView;
                            viewGroup.startViewTransition(view22);
                            animator.addListener(new C2863k(this, view22, z14, bVar3, aVar3));
                            animator.setTarget(view22);
                            animator.start();
                            if (G.M(i14)) {
                                bVar3.toString();
                            }
                            aVar3.f31083b.a(new C2857e(animator, bVar3));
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
            bVar2 = aVar4.f31082a;
            componentCallbacksC2867o = bVar2.f31060c;
            if (zContainsValue) {
                if (G.M(i14)) {
                    Objects.toString(componentCallbacksC2867o);
                }
                aVar4.a();
            } else if (z13) {
                if (G.M(i14)) {
                    Objects.toString(componentCallbacksC2867o);
                }
                aVar4.a();
            } else {
                view3 = componentCallbacksC2867o.mView;
                kotlin.jvm.internal.l.f(context, "context");
                aVarC = aVar4.c(context);
                if (aVarC != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                animation = aVarC.f31150a;
                if (animation != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (bVar2.f31058a != d0.b.EnumC0356b.REMOVED) {
                    view3.startAnimation(animation);
                    aVar4.a();
                } else {
                    viewGroup.startViewTransition(view3);
                    C2872u.b bVar16 = new C2872u.b(animation, viewGroup, view3);
                    bVar16.setAnimationListener(new AnimationAnimationListenerC2865m(view3, aVar4, this, bVar2));
                    view3.startAnimation(bVar16);
                    if (G.M(i14)) {
                        bVar2.toString();
                    }
                }
                aVar4.f31083b.a(new C2858f(view3, aVar4, this, bVar2));
            }
        }
        while (r0.hasNext()) {
            View view23 = bVar15.f31060c.mView;
            d0.b.EnumC0356b enumC0356b4 = bVar15.f31058a;
            kotlin.jvm.internal.l.f(view23, "view");
            enumC0356b4.a(view23);
        }
        arrayList3.clear();
        if (G.M(i14)) {
            Objects.toString(bVar5);
            Objects.toString(bVar);
        }
    }
}
