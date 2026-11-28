package p491Xe;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Property;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import p108F.C1202b0;

/* JADX INFO: renamed from: Xe.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7835h {

    /* JADX INFO: renamed from: a */
    public final C1202b0<String, C7836i> f26720a = new C1202b0<>();

    /* JADX INFO: renamed from: b */
    public final C1202b0<String, PropertyValuesHolder[]> f26721b = new C1202b0<>();

    /* JADX INFO: renamed from: a */
    public static C7835h m10268a(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return m10269b(context, resourceId);
    }

    /* JADX INFO: renamed from: b */
    public static C7835h m10269b(Context context, int i10) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i10);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m10270c(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m10270c(arrayList);
        } catch (Exception unused) {
            Integer.toHexString(i10);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C7835h m10270c(ArrayList arrayList) {
        C7835h c7835h = new C7835h();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Animator animator = (Animator) arrayList.get(i10);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c7835h.m10275h(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = C7829b.f26709b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = C7829b.f26710c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = C7829b.f26711d;
            }
            C7836i c7836i = new C7836i();
            c7836i.f26725d = 0;
            c7836i.f26726e = 1;
            c7836i.f26722a = startDelay;
            c7836i.f26723b = duration;
            c7836i.f26724c = interpolator;
            c7836i.f26725d = objectAnimator.getRepeatCount();
            c7836i.f26726e = objectAnimator.getRepeatMode();
            c7835h.f26720a.put(propertyName, c7836i);
        }
        return c7835h;
    }

    /* JADX INFO: renamed from: d */
    public final <T> ObjectAnimator m10271d(String str, T t9, Property<T, ?> property) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t9, m10272e(str));
        objectAnimatorOfPropertyValuesHolder.setProperty(property);
        m10273f(str).m10276a(objectAnimatorOfPropertyValuesHolder);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: renamed from: e */
    public final PropertyValuesHolder[] m10272e(String str) {
        if (!m10274g(str)) {
            throw new IllegalArgumentException();
        }
        PropertyValuesHolder[] propertyValuesHolderArr = this.f26721b.get(str);
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i10 = 0; i10 < propertyValuesHolderArr.length; i10++) {
            propertyValuesHolderArr2[i10] = propertyValuesHolderArr[i10].clone();
        }
        return propertyValuesHolderArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7835h) {
            return this.f26720a.equals(((C7835h) obj).f26720a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final C7836i m10273f(String str) {
        C1202b0<String, C7836i> c1202b0 = this.f26720a;
        if (c1202b0.get(str) != null) {
            return c1202b0.get(str);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10274g(String str) {
        return this.f26721b.get(str) != null;
    }

    /* JADX INFO: renamed from: h */
    public final void m10275h(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f26721b.put(str, propertyValuesHolderArr);
    }

    public final int hashCode() {
        return this.f26720a.hashCode();
    }

    public final String toString() {
        return "\n" + C7835h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f26720a + "}\n";
    }
}
