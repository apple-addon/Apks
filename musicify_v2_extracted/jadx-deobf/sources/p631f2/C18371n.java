package p631f2;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.C8837a;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.C16311C;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p133G3.C1491f;
import p177I6.C2282P;
import p195J3.C2446B;
import p253M0.C3578k;
import p479X1.AbstractC7575b;
import p479X1.AbstractC7583j;
import p479X1.AbstractC7588o;
import p479X1.C7574a;
import p479X1.C7576c;
import p612e2.AbstractC18229c;
import p612e2.AbstractC18230d;
import p612e2.AbstractC18231e;
import p612e2.C18227a;

/* JADX INFO: renamed from: f2.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18371n {

    /* JADX INFO: renamed from: A */
    public C18368k[] f59116A;

    /* JADX INFO: renamed from: b */
    public final View f59125b;

    /* JADX INFO: renamed from: c */
    public final int f59126c;

    /* JADX INFO: renamed from: j */
    public AbstractC7575b[] f59133j;

    /* JADX INFO: renamed from: k */
    public C7574a f59134k;

    /* JADX INFO: renamed from: o */
    public int[] f59138o;

    /* JADX INFO: renamed from: p */
    public double[] f59139p;

    /* JADX INFO: renamed from: q */
    public double[] f59140q;

    /* JADX INFO: renamed from: r */
    public String[] f59141r;

    /* JADX INFO: renamed from: s */
    public int[] f59142s;

    /* JADX INFO: renamed from: x */
    public HashMap<String, AbstractC18231e> f59147x;

    /* JADX INFO: renamed from: y */
    public HashMap<String, AbstractC18230d> f59148y;

    /* JADX INFO: renamed from: z */
    public HashMap<String, AbstractC18229c> f59149z;

    /* JADX INFO: renamed from: a */
    public final Rect f59124a = new Rect();

    /* JADX INFO: renamed from: d */
    public boolean f59127d = false;

    /* JADX INFO: renamed from: e */
    public int f59128e = -1;

    /* JADX INFO: renamed from: f */
    public final C18375r f59129f = new C18375r();

    /* JADX INFO: renamed from: g */
    public final C18375r f59130g = new C18375r();

    /* JADX INFO: renamed from: h */
    public final C18369l f59131h = new C18369l();

    /* JADX INFO: renamed from: i */
    public final C18369l f59132i = new C18369l();

    /* JADX INFO: renamed from: l */
    public float f59135l = Float.NaN;

    /* JADX INFO: renamed from: m */
    public float f59136m = 0.0f;

    /* JADX INFO: renamed from: n */
    public float f59137n = 1.0f;

    /* JADX INFO: renamed from: t */
    public final float[] f59143t = new float[4];

    /* JADX INFO: renamed from: u */
    public final ArrayList<C18375r> f59144u = new ArrayList<>();

    /* JADX INFO: renamed from: v */
    public final float[] f59145v = new float[1];

    /* JADX INFO: renamed from: w */
    public final ArrayList<AbstractC18361d> f59146w = new ArrayList<>();

    /* JADX INFO: renamed from: B */
    public int f59117B = -1;

    /* JADX INFO: renamed from: C */
    public int f59118C = -1;

    /* JADX INFO: renamed from: D */
    public View f59119D = null;

    /* JADX INFO: renamed from: E */
    public int f59120E = -1;

    /* JADX INFO: renamed from: F */
    public float f59121F = Float.NaN;

    /* JADX INFO: renamed from: G */
    public Interpolator f59122G = null;

    /* JADX INFO: renamed from: H */
    public boolean f59123H = false;

    public C18371n(View view) {
        this.f59125b = view;
        this.f59126c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C8835b) {
            ((ConstraintLayout.C8835b) layoutParams).getClass();
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m24481f(Rect rect, Rect rect2, int i10, int i11, int i12) {
        if (i10 == 1) {
            int i13 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i12 - ((rect.height() + i13) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i10 == 2) {
            int i14 = rect.left + rect.right;
            rect2.left = i11 - ((rect.width() + (rect.top + rect.bottom)) / 2);
            rect2.top = (i14 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i10 == 3) {
            int i15 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i15 / 2);
            rect2.top = i12 - ((rect.height() + i15) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i10 != 4) {
            return;
        }
        int i16 = rect.left + rect.right;
        rect2.left = i11 - ((rect.width() + (rect.bottom + rect.top)) / 2);
        rect2.top = (i16 - rect.height()) / 2;
        rect2.right = rect.width() + rect2.left;
        rect2.bottom = rect.height() + rect2.top;
    }

    /* JADX INFO: renamed from: a */
    public final float m24482a(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f59137n;
            if (f12 != 1.0d) {
                float f13 = this.f59136m;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        C7576c c7576c = this.f59129f.f59258a;
        float f14 = Float.NaN;
        for (C18375r c18375r : this.f59144u) {
            C7576c c7576c2 = c18375r.f59258a;
            if (c7576c2 != null) {
                float f15 = c18375r.f59260c;
                if (f15 < f10) {
                    c7576c = c7576c2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = c18375r.f59260c;
                }
            }
        }
        if (c7576c == null) {
            return f10;
        }
        float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
        double d10 = (f10 - f11) / f16;
        float fMo10068a = (((float) c7576c.mo10068a(d10)) * f16) + f11;
        if (fArr != null) {
            fArr[0] = (float) c7576c.mo10069b(d10);
        }
        return fMo10068a;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    /* JADX INFO: renamed from: b */
    public final void m24483b(double r24, float[] r26, float[] r27) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p631f2.C18371n.m24483b(double, float[], float[]):void");
    }

    /* JADX INFO: renamed from: c */
    public final float m24484c() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double dMo10068a = f11;
            C7576c c7576c = this.f59129f.f59258a;
            float f12 = Float.NaN;
            float f13 = 0.0f;
            for (C18375r c18375r : this.f59144u) {
                C7576c c7576c2 = c18375r.f59258a;
                float f14 = f10;
                if (c7576c2 != null) {
                    float f15 = c18375r.f59260c;
                    if (f15 < f11) {
                        f13 = f15;
                        c7576c = c7576c2;
                    } else if (Float.isNaN(f12)) {
                        f12 = c18375r.f59260c;
                    }
                }
                f10 = f14;
            }
            float f16 = f10;
            if (c7576c != null) {
                if (Float.isNaN(f12)) {
                    f12 = 1.0f;
                }
                float f17 = f12 - f13;
                dMo10068a = (((float) c7576c.mo10068a((f11 - f13) / f17)) * f17) + f13;
            }
            this.f59133j[0].mo10055c(dMo10068a, this.f59139p);
            float f18 = fHypot;
            int i11 = i10;
            this.f59129f.m24523g(dMo10068a, this.f59138o, this.f59139p, fArr, 0);
            fHypot = i11 > 0 ? (float) (Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0])) + ((double) f18)) : f18;
            d10 = fArr[0];
            d11 = fArr[1];
            i10 = i11 + 1;
            f10 = f16;
        }
        return fHypot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final boolean m24485d(float f10, long j10, C3578k c3578k, View view) {
        boolean zMo24247e;
        boolean z10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        AbstractC18231e.d dVar = null;
        float fM24482a = m24482a(f10, null);
        int i10 = this.f59120E;
        if (i10 != -1) {
            float f17 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fM24482a / f17)) * f17;
            float f18 = (fM24482a % f17) / f17;
            if (!Float.isNaN(this.f59121F)) {
                f18 = (f18 + this.f59121F) % 1.0f;
            }
            Interpolator interpolator = this.f59122G;
            fM24482a = ((interpolator != null ? interpolator.getInterpolation(f18) : ((double) f18) > 0.5d ? 1.0f : 0.0f) * f17) + fFloor;
        }
        HashMap<String, AbstractC18230d> map = this.f59148y;
        if (map != null) {
            Iterator<AbstractC18230d> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().mo24245d(view, fM24482a);
            }
        }
        HashMap<String, AbstractC18231e> map2 = this.f59147x;
        if (map2 != null) {
            AbstractC18231e.d dVar2 = null;
            zMo24247e = false;
            for (AbstractC18231e abstractC18231e : map2.values()) {
                if (abstractC18231e instanceof AbstractC18231e.d) {
                    dVar2 = (AbstractC18231e.d) abstractC18231e;
                } else {
                    zMo24247e |= abstractC18231e.mo24247e(fM24482a, j10, c3578k, view);
                }
            }
            dVar = dVar2;
        } else {
            zMo24247e = false;
        }
        AbstractC7575b[] abstractC7575bArr = this.f59133j;
        C18375r c18375r = this.f59129f;
        if (abstractC7575bArr != null) {
            double d10 = fM24482a;
            abstractC7575bArr[0].mo10055c(d10, this.f59139p);
            this.f59133j[0].mo10057e(d10, this.f59140q);
            C7574a c7574a = this.f59134k;
            if (c7574a != null) {
                double[] dArr = this.f59139p;
                f11 = 1.0f;
                if (dArr.length > 0) {
                    c7574a.mo10055c(d10, dArr);
                    this.f59134k.mo10057e(d10, this.f59140q);
                }
            } else {
                f11 = 1.0f;
            }
            if (this.f59123H) {
                zMo24247e = zMo24247e;
                d10 = d10;
                f12 = 2.0f;
            } else {
                int[] iArr = this.f59138o;
                double[] dArr2 = this.f59139p;
                f12 = 2.0f;
                double[] dArr3 = this.f59140q;
                boolean z11 = this.f59127d;
                float f19 = c18375r.f59262e;
                float f20 = c18375r.f59263f;
                float f21 = c18375r.f59264g;
                int i11 = 1;
                float f22 = c18375r.f59265h;
                if (iArr.length != 0) {
                    f13 = f20;
                    if (c18375r.f59256M.length <= iArr[iArr.length - 1]) {
                        int i12 = iArr[iArr.length - 1] + 1;
                        c18375r.f59256M = new double[i12];
                        c18375r.f59257Q = new double[i12];
                    }
                } else {
                    f13 = f20;
                }
                Arrays.fill(c18375r.f59256M, Double.NaN);
                for (int i13 = 0; i13 < iArr.length; i13++) {
                    double[] dArr4 = c18375r.f59256M;
                    int i14 = iArr[i13];
                    dArr4[i14] = dArr2[i13];
                    c18375r.f59257Q[i14] = dArr3[i13];
                }
                float f23 = Float.NaN;
                int i15 = 0;
                float f24 = f13;
                float f25 = f21;
                float f26 = 0.0f;
                float f27 = 0.0f;
                float f28 = 0.0f;
                float f29 = 0.0f;
                while (true) {
                    double[] dArr5 = c18375r.f59256M;
                    f14 = f22;
                    if (i15 >= dArr5.length) {
                        break;
                    }
                    if (Double.isNaN(dArr5[i15])) {
                        f16 = f19;
                    } else {
                        f16 = f19;
                        float f30 = (float) (Double.isNaN(c18375r.f59256M[i15]) ? 0.0d : c18375r.f59256M[i15] + 0.0d);
                        float f31 = (float) c18375r.f59257Q[i15];
                        if (i15 == i11) {
                            f27 = f31;
                            f22 = f14;
                            f19 = f30;
                        } else if (i15 == 2) {
                            f26 = f31;
                            f19 = f16;
                            f22 = f14;
                            f24 = f30;
                        } else if (i15 == 3) {
                            f28 = f31;
                            f19 = f16;
                            f22 = f14;
                            f25 = f30;
                        } else if (i15 == 4) {
                            f29 = f31;
                            f19 = f16;
                            f22 = f30;
                        } else if (i15 == 5) {
                            f19 = f16;
                            f22 = f14;
                            f23 = f30;
                        }
                        i15++;
                        i11 = 1;
                    }
                    f19 = f16;
                    f22 = f14;
                    i15++;
                    i11 = 1;
                }
                float f32 = f19;
                C18371n c18371n = c18375r.f59270y;
                if (c18371n != null) {
                    float[] fArr = new float[2];
                    float[] fArr2 = new float[2];
                    c18371n.m24483b(d10, fArr, fArr2);
                    float f33 = fArr[0];
                    float f34 = fArr[1];
                    float f35 = fArr2[0];
                    float f36 = fArr2[1];
                    double d11 = f33;
                    double d12 = f32;
                    double d13 = f24;
                    float fSin = (float) (((Math.sin(d13) * d12) + d11) - ((double) (f25 / 2.0f)));
                    float fCos = (float) ((((double) f34) - (Math.cos(d13) * d12)) - ((double) (f14 / 2.0f)));
                    double d14 = f27;
                    double dSin = Math.sin(d13) * d14;
                    double dCos = Math.cos(d13) * d12;
                    double d15 = f26;
                    float f37 = (float) ((dCos * d15) + dSin + ((double) f35));
                    float fSin2 = (float) ((Math.sin(d13) * d12 * d15) + (((double) f36) - (Math.cos(d13) * d14)));
                    if (dArr3.length >= 2) {
                        dArr3[0] = f37;
                        dArr3[1] = fSin2;
                    }
                    if (!Float.isNaN(f23)) {
                        view.setRotation((float) (Math.toDegrees(Math.atan2(fSin2, f37)) + ((double) f23)));
                    }
                    f15 = fSin;
                    f24 = fCos;
                } else {
                    if (!Float.isNaN(f23)) {
                        view.setRotation((float) (Math.toDegrees(Math.atan2((f29 / 2.0f) + f26, (f28 / 2.0f) + f27)) + ((double) f23) + ((double) 0.0f)));
                    }
                    f15 = f32;
                }
                if (view instanceof InterfaceC18360c) {
                    ((InterfaceC18360c) view).m24463a();
                } else {
                    float f38 = f15 + 0.5f;
                    int i16 = (int) f38;
                    float f39 = f24 + 0.5f;
                    int i17 = (int) f39;
                    int i18 = (int) (f38 + f25);
                    int i19 = (int) (f39 + f14);
                    int i20 = i18 - i16;
                    int i21 = i19 - i17;
                    if (i20 != view.getMeasuredWidth() || i21 != view.getMeasuredHeight() || z11) {
                        view.measure(View.MeasureSpec.makeMeasureSpec(i20, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(i21, C16311C.BUFFER_FLAG_ENCRYPTED));
                    }
                    view.layout(i16, i17, i18, i19);
                }
                this.f59127d = false;
            }
            if (this.f59118C != -1) {
                if (this.f59119D == null) {
                    this.f59119D = ((View) view.getParent()).findViewById(this.f59118C);
                }
                View view2 = this.f59119D;
                if (view2 != null) {
                    float bottom = (this.f59119D.getBottom() + view2.getTop()) / f12;
                    float right = (this.f59119D.getRight() + this.f59119D.getLeft()) / f12;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        float left = right - view.getLeft();
                        float top = bottom - view.getTop();
                        view.setPivotX(left);
                        view.setPivotY(top);
                    }
                }
            }
            HashMap<String, AbstractC18230d> map3 = this.f59148y;
            if (map3 != null) {
                for (AbstractC18230d abstractC18230d : map3.values()) {
                    if (abstractC18230d instanceof AbstractC18230d.d) {
                        double[] dArr6 = this.f59140q;
                        if (dArr6.length > 1) {
                            view.setRotation(((AbstractC18230d.d) abstractC18230d).m10080a(fM24482a) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
            }
            if (dVar != 0) {
                double[] dArr7 = this.f59140q;
                double d16 = dArr7[0];
                double d17 = dArr7[1];
                AbstractC18231e.d dVar3 = dVar;
                view.setRotation(dVar3.m24246d(fM24482a, j10, c3578k, view) + ((float) Math.toDegrees(Math.atan2(d17, d16))));
                z10 = zMo24247e | dVar3.f25829h;
            } else {
                z10 = zMo24247e;
            }
            int i22 = 1;
            while (true) {
                AbstractC7575b[] abstractC7575bArr2 = this.f59133j;
                if (i22 >= abstractC7575bArr2.length) {
                    break;
                }
                AbstractC7575b abstractC7575b = abstractC7575bArr2[i22];
                float[] fArr3 = this.f59143t;
                abstractC7575b.mo10056d(d10, fArr3);
                C18227a.m24241b(c18375r.f59254H.get(this.f59141r[i22 - 1]), view, fArr3);
                i22++;
            }
            C18369l c18369l = this.f59131h;
            if (c18369l.f59103b == 0) {
                if (fM24482a <= 0.0f) {
                    view.setVisibility(c18369l.f59104c);
                } else {
                    C18369l c18369l2 = this.f59132i;
                    if (fM24482a >= f11) {
                        view.setVisibility(c18369l2.f59104c);
                    } else if (c18369l2.f59104c != c18369l.f59104c) {
                        view.setVisibility(0);
                    }
                }
            }
            if (this.f59116A != null) {
                int i23 = 0;
                while (true) {
                    C18368k[] c18368kArr = this.f59116A;
                    if (i23 >= c18368kArr.length) {
                        break;
                    }
                    c18368kArr[i23].m24475g(view, fM24482a);
                    i23++;
                }
            }
        } else {
            boolean z12 = zMo24247e;
            float f40 = c18375r.f59262e;
            C18375r c18375r2 = this.f59130g;
            float fM3637a = C2282P.m3637a(c18375r2.f59262e, f40, fM24482a, f40);
            float f41 = c18375r.f59263f;
            float fM3637a2 = C2282P.m3637a(c18375r2.f59263f, f41, fM24482a, f41);
            float f42 = c18375r.f59264g;
            float f43 = c18375r2.f59264g;
            float fM3637a3 = C2282P.m3637a(f43, f42, fM24482a, f42);
            float f44 = c18375r.f59265h;
            float f45 = c18375r2.f59265h;
            float f46 = fM3637a + 0.5f;
            int i24 = (int) f46;
            float f47 = fM3637a2 + 0.5f;
            int i25 = (int) f47;
            int i26 = (int) (f46 + fM3637a3);
            int iM3637a = (int) (f47 + C2282P.m3637a(f45, f44, fM24482a, f44));
            int i27 = i26 - i24;
            int i28 = iM3637a - i25;
            if (f43 != f42 || f45 != f44 || this.f59127d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i27, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(i28, C16311C.BUFFER_FLAG_ENCRYPTED));
                this.f59127d = false;
            }
            view.layout(i24, i25, i26, iM3637a);
            z10 = z12;
        }
        HashMap<String, AbstractC18229c> map4 = this.f59149z;
        if (map4 != null) {
            for (AbstractC18229c abstractC18229c : map4.values()) {
                if (abstractC18229c instanceof AbstractC18229c.d) {
                    double[] dArr8 = this.f59140q;
                    view.setRotation(((AbstractC18229c.d) abstractC18229c).m10072a(fM24482a) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    abstractC18229c.mo24244d(view, fM24482a);
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: e */
    public final void m24486e(C18375r c18375r) {
        c18375r.m24524n((int) this.f59125b.getX(), (int) this.f59125b.getY(), this.f59125b.getWidth(), this.f59125b.getHeight());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:218:0x066d  */
    /* JADX WARN: Code duplicated, block: B:356:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:562:0x0f94  */
    /* JADX WARN: Code duplicated, block: B:599:0x1044 A[PHI: r2 r3
      0x1044: PHI (r2v20 java.lang.String) = (r2v19 java.lang.String), (r2v21 java.lang.String) binds: [B:598:0x1042, B:594:0x1029] A[DONT_GENERATE, DONT_INLINE]
      0x1044: PHI (r3v26 java.lang.String) = (r3v25 java.lang.String), (r3v27 java.lang.String) binds: [B:598:0x1042, B:594:0x1029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:639:0x1173  */
    /* JADX WARN: Code duplicated, block: B:641:0x1183  */
    /* JADX INFO: renamed from: g */
    public final void m24487g(int i10, int i11) {
        String str;
        String str2;
        ArrayList arrayList;
        HashSet<String> hashSet;
        HashSet<String> hashSet2;
        ArrayList<C18375r> arrayList2;
        C18375r c18375r;
        C18375r c18375r2;
        HashSet<String> hashSet3;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Object obj;
        String str9;
        String str10;
        Object obj2;
        C18375r[] c18375rArr;
        Object obj3;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        byte b10;
        byte b11;
        AbstractC18229c iVar;
        AbstractC18229c bVar;
        AbstractC18229c gVar;
        C8837a c8837a;
        HashSet<String> hashSet4;
        Iterator<String> it;
        HashMap<String, Integer> map;
        String str16;
        Object obj4;
        String str17;
        String str18;
        byte b12;
        byte b13;
        AbstractC7588o gVar2;
        AbstractC7588o abstractC7588o;
        AbstractC7588o iVar2;
        C8837a c8837a2;
        Integer num;
        HashSet<String> hashSet5;
        ArrayList<C18375r> arrayList3;
        HashSet<String> hashSet6;
        Iterator<String> it2;
        HashSet<String> hashSet7;
        C18375r c18375r3;
        C18375r c18375r4;
        Object obj5;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        byte b14;
        byte b15;
        AbstractC7583j kVar;
        AbstractC7583j iVar3;
        C8837a c8837a3;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        C18375r c18375r5;
        HashSet<String> hashSet8;
        HashSet<String> hashSet9;
        HashMap<String, Integer> map2;
        float fMin;
        float fM3637a;
        String str31 = "translationY";
        String str32 = "translationX";
        String str33 = "scaleY";
        String str34 = "scaleX";
        String str35 = "rotationY";
        String str36 = "progress";
        new HashSet();
        HashSet<String> hashSet10 = new HashSet<>();
        HashSet<String> hashSet11 = new HashSet<>();
        HashSet<String> hashSet12 = new HashSet<>();
        HashSet<String> hashSet13 = hashSet10;
        HashMap<String, Integer> map3 = new HashMap<>();
        int i12 = this.f59117B;
        HashSet<String> hashSet14 = hashSet12;
        C18375r c18375r6 = this.f59129f;
        if (i12 != -1) {
            c18375r6.f59267k = i12;
        }
        C18369l c18369l = this.f59131h;
        float f10 = c18369l.f59102a;
        C18375r c18375r7 = c18375r6;
        C18369l c18369l2 = this.f59132i;
        if (C18369l.m24477g(f10, c18369l2.f59102a)) {
            hashSet11.add("alpha");
        }
        if (C18369l.m24477g(c18369l.f59105d, c18369l2.f59105d)) {
            hashSet11.add("elevation");
        }
        int i13 = c18369l.f59104c;
        int i14 = c18369l2.f59104c;
        if (i13 != i14 && c18369l.f59103b == 0 && (i13 == 0 || i14 == 0)) {
            hashSet11.add("alpha");
        }
        if (C18369l.m24477g(c18369l.f59106e, c18369l2.f59106e)) {
            hashSet11.add("rotation");
        }
        if (!Float.isNaN(c18369l.f59099L) || !Float.isNaN(c18369l2.f59099L)) {
            hashSet11.add("transitionPathRotate");
        }
        if (!Float.isNaN(c18369l.f59100M) || !Float.isNaN(c18369l2.f59100M)) {
            hashSet11.add("progress");
        }
        if (C18369l.m24477g(c18369l.f59107f, c18369l2.f59107f)) {
            hashSet11.add("rotationX");
        }
        if (C18369l.m24477g(c18369l.f59108g, c18369l2.f59108g)) {
            hashSet11.add("rotationY");
        }
        if (C18369l.m24477g(c18369l.f59111k, c18369l2.f59111k)) {
            hashSet11.add("transformPivotX");
        }
        if (C18369l.m24477g(c18369l.f59112l, c18369l2.f59112l)) {
            hashSet11.add("transformPivotY");
        }
        if (C18369l.m24477g(c18369l.f59109h, c18369l2.f59109h)) {
            hashSet11.add("scaleX");
        }
        if (C18369l.m24477g(c18369l.f59110j, c18369l2.f59110j)) {
            hashSet11.add("scaleY");
        }
        if (C18369l.m24477g(c18369l.f59113x, c18369l2.f59113x)) {
            hashSet11.add("translationX");
        }
        if (C18369l.m24477g(c18369l.f59114y, c18369l2.f59114y)) {
            hashSet11.add("translationY");
        }
        if (C18369l.m24477g(c18369l.f59098H, c18369l2.f59098H)) {
            str = "translationZ";
            hashSet11.add(str);
        } else {
            str = "translationZ";
        }
        ArrayList<AbstractC18361d> arrayList4 = this.f59146w;
        C18375r c18375r8 = this.f59130g;
        ArrayList<C18375r> arrayList5 = this.f59144u;
        Object obj6 = "rotationX";
        if (arrayList4 != null) {
            ArrayList arrayList6 = null;
            for (AbstractC18361d abstractC18361d : arrayList4) {
                String str37 = str35;
                if (abstractC18361d instanceof C18365h) {
                    C18365h c18365h = (C18365h) abstractC18361d;
                    C18375r c18375r9 = new C18375r();
                    str27 = str32;
                    c18375r9.f59259b = 0;
                    c18375r9.f59266j = Float.NaN;
                    c18375r9.f59267k = -1;
                    c18375r9.f59268l = -1;
                    c18375r9.f59269x = Float.NaN;
                    c18375r9.f59270y = null;
                    c18375r9.f59254H = new LinkedHashMap<>();
                    c18375r9.f59255L = 0;
                    str26 = str31;
                    c18375r9.f59256M = new double[18];
                    c18375r9.f59257Q = new double[18];
                    c18375r5 = c18375r7;
                    str25 = str;
                    if (c18375r5.f59268l != -1) {
                        float f11 = c18365h.f59006a / 100.0f;
                        c18375r9.f59260c = f11;
                        c18375r9.f59259b = c18365h.f59050h;
                        c18375r9.f59255L = c18365h.f59057o;
                        float f12 = Float.isNaN(c18365h.f59051i) ? f11 : c18365h.f59051i;
                        str30 = str36;
                        float f13 = Float.isNaN(c18365h.f59052j) ? f11 : c18365h.f59052j;
                        str29 = str34;
                        float f14 = c18375r8.f59264g;
                        float f15 = c18375r5.f59264g;
                        float f16 = f14 - f15;
                        float f17 = c18375r8.f59265h;
                        float f18 = c18375r5.f59265h;
                        c18375r9.f59261d = c18375r9.f59260c;
                        c18375r9.f59264g = (int) ((f16 * f12) + f15);
                        c18375r9.f59265h = (int) (((f17 - f18) * f13) + f18);
                        int i15 = c18365h.f59057o;
                        str28 = str33;
                        if (i15 == 1) {
                            float f19 = Float.isNaN(c18365h.f59053k) ? f11 : c18365h.f59053k;
                            float f20 = c18375r8.f59262e;
                            float f21 = c18375r5.f59262e;
                            c18375r9.f59262e = C2282P.m3637a(f20, f21, f19, f21);
                            if (!Float.isNaN(c18365h.f59054l)) {
                                f11 = c18365h.f59054l;
                            }
                            float f22 = c18375r8.f59263f;
                            float f23 = c18375r5.f59263f;
                            c18375r9.f59263f = C2282P.m3637a(f22, f23, f11, f23);
                        } else if (i15 != 2) {
                            float f24 = Float.isNaN(c18365h.f59053k) ? f11 : c18365h.f59053k;
                            float f25 = c18375r8.f59262e;
                            float f26 = c18375r5.f59262e;
                            c18375r9.f59262e = C2282P.m3637a(f25, f26, f24, f26);
                            if (!Float.isNaN(c18365h.f59054l)) {
                                f11 = c18365h.f59054l;
                            }
                            float f27 = c18375r8.f59263f;
                            float f28 = c18375r5.f59263f;
                            c18375r9.f59263f = C2282P.m3637a(f27, f28, f11, f28);
                        } else {
                            if (Float.isNaN(c18365h.f59053k)) {
                                float f29 = c18375r8.f59262e;
                                float f30 = c18375r5.f59262e;
                                fMin = C2282P.m3637a(f29, f30, f11, f30);
                            } else {
                                fMin = Math.min(f13, f12) * c18365h.f59053k;
                            }
                            c18375r9.f59262e = fMin;
                            if (Float.isNaN(c18365h.f59054l)) {
                                float f31 = c18375r8.f59263f;
                                float f32 = c18375r5.f59263f;
                                fM3637a = C2282P.m3637a(f31, f32, f11, f32);
                            } else {
                                fM3637a = c18365h.f59054l;
                            }
                            c18375r9.f59263f = fM3637a;
                        }
                        c18375r9.f59268l = c18375r5.f59268l;
                        c18375r9.f59258a = C7576c.m10067c(c18365h.f59048f);
                        c18375r9.f59267k = c18365h.f59049g;
                    } else {
                        str28 = str33;
                        str29 = str34;
                        str30 = str36;
                        int i16 = c18365h.f59057o;
                        if (i16 == 1) {
                            float f33 = c18365h.f59006a / 100.0f;
                            c18375r9.f59260c = f33;
                            c18375r9.f59259b = c18365h.f59050h;
                            float f34 = Float.isNaN(c18365h.f59051i) ? f33 : c18365h.f59051i;
                            float f35 = Float.isNaN(c18365h.f59052j) ? f33 : c18365h.f59052j;
                            float f36 = c18375r8.f59264g - c18375r5.f59264g;
                            float f37 = c18375r8.f59265h - c18375r5.f59265h;
                            c18375r9.f59261d = c18375r9.f59260c;
                            if (!Float.isNaN(c18365h.f59053k)) {
                                f33 = c18365h.f59053k;
                            }
                            float f38 = c18375r5.f59262e;
                            float f39 = c18375r5.f59264g;
                            float f40 = (f39 / 2.0f) + f38;
                            float f41 = c18375r5.f59263f;
                            float f42 = c18375r5.f59265h;
                            float f43 = ((c18375r8.f59264g / 2.0f) + c18375r8.f59262e) - f40;
                            float f44 = ((c18375r8.f59265h / 2.0f) + c18375r8.f59263f) - ((f42 / 2.0f) + f41);
                            float f45 = f43 * f33;
                            float f46 = f34 * f36;
                            float f47 = f46 / 2.0f;
                            c18375r9.f59262e = (int) ((f38 + f45) - f47);
                            float f48 = f33 * f44;
                            float f49 = f35 * f37;
                            float f50 = f49 / 2.0f;
                            c18375r9.f59263f = (int) ((f41 + f48) - f50);
                            c18375r9.f59264g = (int) (f39 + f46);
                            c18375r9.f59265h = (int) (f42 + f49);
                            float f51 = Float.isNaN(c18365h.f59054l) ? 0.0f : c18365h.f59054l;
                            float f52 = (-f44) * f51;
                            float f53 = f43 * f51;
                            c18375r9.f59255L = 1;
                            float f54 = (int) ((c18375r5.f59262e + f45) - f47);
                            float f55 = (int) ((c18375r5.f59263f + f48) - f50);
                            c18375r9.f59262e = f54 + f52;
                            c18375r9.f59263f = f55 + f53;
                            c18375r9.f59268l = c18375r9.f59268l;
                            c18375r9.f59258a = C7576c.m10067c(c18365h.f59048f);
                            c18375r9.f59267k = c18365h.f59049g;
                        } else if (i16 != 2) {
                            float f56 = c18365h.f59006a / 100.0f;
                            c18375r9.f59260c = f56;
                            c18375r9.f59259b = c18365h.f59050h;
                            float f57 = Float.isNaN(c18365h.f59051i) ? f56 : c18365h.f59051i;
                            float f58 = Float.isNaN(c18365h.f59052j) ? f56 : c18365h.f59052j;
                            float f59 = c18375r8.f59264g;
                            float f60 = c18375r5.f59264g;
                            float f61 = f59 - f60;
                            float f62 = c18375r8.f59265h;
                            float f63 = c18375r5.f59265h;
                            float f64 = f62 - f63;
                            c18375r9.f59261d = c18375r9.f59260c;
                            float f65 = c18375r5.f59262e;
                            float f66 = (f60 / 2.0f) + f65;
                            float f67 = c18375r5.f59263f;
                            float f68 = ((f59 / 2.0f) + c18375r8.f59262e) - f66;
                            float f69 = ((f62 / 2.0f) + c18375r8.f59263f) - ((f63 / 2.0f) + f67);
                            float f70 = f61 * f57;
                            float f71 = f70 / 2.0f;
                            c18375r9.f59262e = (int) (((f68 * f56) + f65) - f71);
                            float f72 = f64 * f58;
                            float f73 = f72 / 2.0f;
                            c18375r9.f59263f = (int) (((f69 * f56) + f67) - f73);
                            c18375r9.f59264g = (int) (f60 + f70);
                            c18375r9.f59265h = (int) (f63 + f72);
                            float f74 = Float.isNaN(c18365h.f59053k) ? f56 : c18365h.f59053k;
                            float f75 = Float.isNaN(c18365h.f59056n) ? 0.0f : c18365h.f59056n;
                            float f76 = f74;
                            float f77 = Float.isNaN(c18365h.f59054l) ? f56 : c18365h.f59054l;
                            float f78 = Float.isNaN(c18365h.f59055m) ? 0.0f : c18365h.f59055m;
                            c18375r9.f59255L = 0;
                            c18375r9.f59262e = (int) (((f78 * f69) + ((f76 * f68) + c18375r5.f59262e)) - f71);
                            c18375r9.f59263f = (int) (((f69 * f77) + ((f68 * f75) + c18375r5.f59263f)) - f73);
                            c18375r9.f59258a = C7576c.m10067c(c18365h.f59048f);
                            c18375r9.f59267k = c18365h.f59049g;
                        } else {
                            float f79 = c18365h.f59006a / 100.0f;
                            c18375r9.f59260c = f79;
                            c18375r9.f59259b = c18365h.f59050h;
                            float f80 = Float.isNaN(c18365h.f59051i) ? f79 : c18365h.f59051i;
                            float f81 = Float.isNaN(c18365h.f59052j) ? f79 : c18365h.f59052j;
                            float f82 = c18375r8.f59264g;
                            float f83 = c18375r5.f59264g;
                            float f84 = f82 - f83;
                            float f85 = c18375r8.f59265h;
                            float f86 = c18375r5.f59265h;
                            float f87 = f85 - f86;
                            c18375r9.f59261d = c18375r9.f59260c;
                            float f88 = c18375r5.f59262e;
                            float f89 = (f83 / 2.0f) + f88;
                            float f90 = c18375r5.f59263f;
                            float f91 = (f82 / 2.0f) + c18375r8.f59262e;
                            float f92 = ((f85 / 2.0f) + c18375r8.f59263f) - ((f86 / 2.0f) + f90);
                            float f93 = f84 * f80;
                            c18375r9.f59262e = (int) ((((f91 - f89) * f79) + f88) - (f93 / 2.0f));
                            float f94 = f87 * f81;
                            c18375r9.f59263f = (int) (((f92 * f79) + f90) - (f94 / 2.0f));
                            c18375r9.f59264g = (int) (f83 + f93);
                            c18375r9.f59265h = (int) (f86 + f94);
                            c18375r9.f59255L = 2;
                            if (!Float.isNaN(c18365h.f59053k)) {
                                c18375r9.f59262e = (int) (c18365h.f59053k * ((int) (i10 - c18375r9.f59264g)));
                            }
                            if (!Float.isNaN(c18365h.f59054l)) {
                                c18375r9.f59263f = (int) (c18365h.f59054l * ((int) (i11 - c18375r9.f59265h)));
                            }
                            c18375r9.f59268l = c18375r9.f59268l;
                            c18375r9.f59258a = C7576c.m10067c(c18365h.f59048f);
                            c18375r9.f59267k = c18365h.f59049g;
                        }
                    }
                    arrayList5.add((-Collections.binarySearch(arrayList5, c18375r9)) - 1, c18375r9);
                    int i17 = c18365h.f59059e;
                    if (i17 != -1) {
                        this.f59128e = i17;
                    }
                    hashSet9 = hashSet13;
                    map2 = map3;
                    hashSet8 = hashSet14;
                } else {
                    str25 = str;
                    str26 = str31;
                    str27 = str32;
                    str28 = str33;
                    str29 = str34;
                    str30 = str36;
                    c18375r5 = c18375r7;
                    if (abstractC18361d instanceof C18363f) {
                        hashSet8 = hashSet14;
                        abstractC18361d.mo24467d(hashSet8);
                        hashSet9 = hashSet13;
                    } else {
                        hashSet8 = hashSet14;
                        if (abstractC18361d instanceof C18367j) {
                            hashSet9 = hashSet13;
                            abstractC18361d.mo24467d(hashSet9);
                        } else {
                            hashSet9 = hashSet13;
                            if (abstractC18361d instanceof C18368k) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                ArrayList arrayList7 = arrayList6;
                                arrayList7.add((C18368k) abstractC18361d);
                                arrayList6 = arrayList7;
                            } else {
                                map2 = map3;
                                abstractC18361d.mo24469f(map2);
                                abstractC18361d.mo24467d(hashSet11);
                            }
                        }
                    }
                    map2 = map3;
                }
                hashSet14 = hashSet8;
                c18375r7 = c18375r5;
                hashSet13 = hashSet9;
                map3 = map2;
                str35 = str37;
                str32 = str27;
                str31 = str26;
                str = str25;
                str36 = str30;
                str34 = str29;
                str33 = str28;
            }
            str2 = str34;
            arrayList = arrayList6;
        } else {
            str2 = "scaleX";
            arrayList = null;
        }
        String str38 = str;
        String str39 = str31;
        String str40 = str32;
        String str41 = str33;
        String str42 = str35;
        String str43 = str36;
        HashSet<String> hashSet15 = hashSet13;
        HashMap<String, Integer> map4 = map3;
        HashSet<String> hashSet16 = hashSet14;
        C18375r c18375r10 = c18375r7;
        if (arrayList != null) {
            this.f59116A = (C18368k[]) arrayList.toArray(new C18368k[0]);
        }
        String str44 = "CUSTOM,";
        String str45 = ",";
        if (hashSet11.isEmpty()) {
            hashSet = hashSet16;
            hashSet2 = hashSet11;
            arrayList2 = arrayList5;
            c18375r = c18375r8;
            c18375r2 = c18375r10;
            hashSet3 = hashSet15;
            str3 = str39;
            str4 = str38;
            str5 = str43;
            str6 = str2;
            str7 = str41;
        } else {
            this.f59148y = new HashMap<>();
            Iterator<String> it3 = hashSet11.iterator();
            while (it3.hasNext()) {
                String next = it3.next();
                if (!next.startsWith("CUSTOM,")) {
                    hashSet5 = hashSet16;
                    arrayList3 = arrayList5;
                    hashSet6 = hashSet15;
                    it2 = it3;
                    switch (next.hashCode()) {
                        case -1249320806:
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            b14 = next.equals(obj5) ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            String str46 = str42;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            if (next.equals(str46)) {
                                str42 = str46;
                                obj5 = obj6;
                                b14 = 1;
                            } else {
                                str42 = str46;
                                obj5 = obj6;
                            }
                            break;
                        case -1225497657:
                            hashSet7 = hashSet11;
                            c18375r4 = c18375r10;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            if (next.equals(str19)) {
                                c18375r3 = c18375r8;
                                obj5 = obj6;
                                b14 = 2;
                            } else {
                                c18375r3 = c18375r8;
                                obj5 = obj6;
                            }
                            break;
                        case -1225497656:
                            hashSet7 = hashSet11;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            c18375r3 = c18375r8;
                            if (next.equals(str20)) {
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                b14 = 3;
                            } else {
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                            }
                            break;
                        case -1225497655:
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            if (next.equals(str21)) {
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                b14 = 4;
                            } else {
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                            }
                            break;
                        case -1001078227:
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            if (next.equals(str22)) {
                                str21 = str38;
                                b14 = 5;
                            } else {
                                str21 = str38;
                            }
                            break;
                        case -908189618:
                            str23 = str2;
                            str24 = str41;
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            if (next.equals(str23)) {
                                str22 = str43;
                                b14 = 6;
                            } else {
                                str22 = str43;
                            }
                            break;
                        case -908189617:
                            str24 = str41;
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            if (next.equals(str24)) {
                                str23 = str2;
                                b14 = 7;
                            } else {
                                str23 = str2;
                            }
                            break;
                        case -797520672:
                            if (next.equals("waveVariesBy")) {
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                str21 = str38;
                                str22 = str43;
                                str23 = str2;
                                str24 = str41;
                                b14 = 8;
                            } else {
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                str21 = str38;
                                str22 = str43;
                                str23 = str2;
                                str24 = str41;
                            }
                            break;
                        case -760884510:
                            if (next.equals("transformPivotX")) {
                                b15 = 9;
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                str21 = str38;
                                str22 = str43;
                                str23 = str2;
                                b14 = b15;
                                str24 = str41;
                            }
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            break;
                        case -760884509:
                            if (next.equals("transformPivotY")) {
                                b15 = 10;
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                str21 = str38;
                                str22 = str43;
                                str23 = str2;
                                b14 = b15;
                                str24 = str41;
                            }
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            break;
                        case -40300674:
                            if (next.equals("rotation")) {
                                b15 = 11;
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                str21 = str38;
                                str22 = str43;
                                str23 = str2;
                                b14 = b15;
                                str24 = str41;
                            }
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            break;
                        case -4379043:
                            if (next.equals("elevation")) {
                                b15 = 12;
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                str21 = str38;
                                str22 = str43;
                                str23 = str2;
                                b14 = b15;
                                str24 = str41;
                            }
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            break;
                        case 37232917:
                            if (next.equals("transitionPathRotate")) {
                                b15 = 13;
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                str21 = str38;
                                str22 = str43;
                                str23 = str2;
                                b14 = b15;
                                str24 = str41;
                            }
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            break;
                        case 92909918:
                            if (next.equals("alpha")) {
                                b15 = 14;
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                str21 = str38;
                                str22 = str43;
                                str23 = str2;
                                b14 = b15;
                                str24 = str41;
                            }
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            break;
                        case 156108012:
                            if (next.equals("waveOffset")) {
                                b15 = 15;
                                hashSet7 = hashSet11;
                                c18375r3 = c18375r8;
                                c18375r4 = c18375r10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                str21 = str38;
                                str22 = str43;
                                str23 = str2;
                                b14 = b15;
                                str24 = str41;
                            }
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            break;
                        default:
                            hashSet7 = hashSet11;
                            c18375r3 = c18375r8;
                            c18375r4 = c18375r10;
                            obj5 = obj6;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            break;
                    }
                    switch (b14) {
                        case 0:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = new AbstractC18230d.i();
                            break;
                        case 1:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = new AbstractC18230d.j();
                            break;
                        case 2:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = new AbstractC18230d.m();
                            break;
                        case 3:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = new AbstractC18230d.n();
                            break;
                        case 4:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = new AbstractC18230d.o();
                            break;
                        case 5:
                            obj6 = obj5;
                            AbstractC18230d.g gVar3 = new AbstractC18230d.g();
                            str40 = str19;
                            gVar3.f58602f = false;
                            iVar3 = gVar3;
                            break;
                        case 6:
                            kVar = new AbstractC18230d.k();
                            AbstractC7583j abstractC7583j = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j;
                            str40 = str19;
                            break;
                        case 7:
                            kVar = new AbstractC18230d.l();
                            AbstractC7583j abstractC7583j2 = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j2;
                            str40 = str19;
                            break;
                        case 8:
                            kVar = new AbstractC18230d.a();
                            AbstractC7583j abstractC7583j3 = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j3;
                            str40 = str19;
                            break;
                        case 9:
                            kVar = new AbstractC18230d.e();
                            AbstractC7583j abstractC7583j4 = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j4;
                            str40 = str19;
                            break;
                        case 10:
                            kVar = new AbstractC18230d.f();
                            AbstractC7583j abstractC7583j5 = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j5;
                            str40 = str19;
                            break;
                        case 11:
                            kVar = new AbstractC18230d.h();
                            AbstractC7583j abstractC7583j6 = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j6;
                            str40 = str19;
                            break;
                        case 12:
                            kVar = new AbstractC18230d.c();
                            AbstractC7583j abstractC7583j7 = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j7;
                            str40 = str19;
                            break;
                        case 13:
                            kVar = new AbstractC18230d.d();
                            AbstractC7583j abstractC7583j8 = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j8;
                            str40 = str19;
                            break;
                        case 14:
                            kVar = new AbstractC18230d.a();
                            AbstractC7583j abstractC7583j9 = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j9;
                            str40 = str19;
                            break;
                        case 15:
                            kVar = new AbstractC18230d.a();
                            AbstractC7583j abstractC7583j10 = kVar;
                            obj6 = obj5;
                            iVar3 = abstractC7583j10;
                            str40 = str19;
                            break;
                        default:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = null;
                            break;
                    }
                } else {
                    hashSet5 = hashSet16;
                    SparseArray<C8837a> sparseArray = new SparseArray<>();
                    arrayList3 = arrayList5;
                    String str47 = next.split(",")[1];
                    for (AbstractC18361d abstractC18361d2 : arrayList4) {
                        HashSet<String> hashSet17 = hashSet15;
                        Iterator<String> it4 = it3;
                        HashMap<String, C8837a> map5 = abstractC18361d2.f59009d;
                        if (map5 != null && (c8837a3 = map5.get(str47)) != null) {
                            sparseArray.append(abstractC18361d2.f59006a, c8837a3);
                        }
                        it3 = it4;
                        hashSet15 = hashSet17;
                    }
                    hashSet6 = hashSet15;
                    it2 = it3;
                    AbstractC18230d.b bVar2 = new AbstractC18230d.b();
                    String str48 = next.split(",")[1];
                    bVar2.f58600f = sparseArray;
                    hashSet7 = hashSet11;
                    c18375r3 = c18375r8;
                    c18375r4 = c18375r10;
                    str20 = str39;
                    str21 = str38;
                    str22 = str43;
                    str24 = str41;
                    iVar3 = bVar2;
                    str23 = str2;
                }
                if (iVar3 != null) {
                    iVar3.f25797e = next;
                    this.f59148y.put(next, (AbstractC18230d) iVar3);
                }
                str41 = str24;
                str39 = str20;
                str2 = str23;
                str43 = str22;
                str38 = str21;
                hashSet11 = hashSet7;
                arrayList5 = arrayList3;
                hashSet16 = hashSet5;
                c18375r10 = c18375r4;
                hashSet15 = hashSet6;
                c18375r8 = c18375r3;
                it3 = it2;
            }
            hashSet = hashSet16;
            hashSet2 = hashSet11;
            arrayList2 = arrayList5;
            c18375r = c18375r8;
            c18375r2 = c18375r10;
            hashSet3 = hashSet15;
            str3 = str39;
            str4 = str38;
            str5 = str43;
            str6 = str2;
            str7 = str41;
            if (arrayList4 != null) {
                for (AbstractC18361d abstractC18361d3 : arrayList4) {
                    if (abstractC18361d3 instanceof C18362e) {
                        abstractC18361d3.mo24464a(this.f59148y);
                    }
                }
            }
            c18369l.m24478a(this.f59148y, 0);
            c18369l2.m24478a(this.f59148y, 100);
            Iterator<String> it5 = this.f59148y.keySet().iterator();
            while (it5.hasNext()) {
                String next2 = it5.next();
                int iIntValue = (!map4.containsKey(next2) || (num = map4.get(next2)) == null) ? 0 : num.intValue();
                Iterator<String> it6 = it5;
                AbstractC18230d abstractC18230d = this.f59148y.get(next2);
                if (abstractC18230d != null) {
                    abstractC18230d.mo10082c(iIntValue);
                }
                it5 = it6;
            }
        }
        if (hashSet3.isEmpty()) {
            str8 = "CUSTOM,";
            obj = obj6;
            str9 = str42;
            str10 = str40;
        } else {
            if (this.f59147x == null) {
                this.f59147x = new HashMap<>();
            }
            Iterator<String> it7 = hashSet3.iterator();
            while (it7.hasNext()) {
                String next3 = it7.next();
                if (!this.f59147x.containsKey(next3)) {
                    if (!next3.startsWith(str44)) {
                        it = it7;
                        map = map4;
                        str16 = str44;
                        switch (next3.hashCode()) {
                            case -1249320806:
                                obj4 = obj6;
                                str17 = str42;
                                str18 = str40;
                                b12 = next3.equals(obj4) ? (byte) 0 : (byte) -1;
                                break;
                            case -1249320805:
                                str17 = str42;
                                str18 = str40;
                                if (next3.equals(str17)) {
                                    obj4 = obj6;
                                    b12 = 1;
                                } else {
                                    obj4 = obj6;
                                }
                                break;
                            case -1225497657:
                                str18 = str40;
                                obj4 = obj6;
                                if (next3.equals(str18)) {
                                    str17 = str42;
                                    b12 = 2;
                                } else {
                                    str17 = str42;
                                }
                                break;
                            case -1225497656:
                                if (next3.equals(str3)) {
                                    b12 = 3;
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                }
                                obj4 = obj6;
                                str17 = str42;
                                str18 = str40;
                                break;
                            case -1225497655:
                                if (next3.equals(str4)) {
                                    b12 = 4;
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                }
                                obj4 = obj6;
                                str17 = str42;
                                str18 = str40;
                                break;
                            case -1001078227:
                                if (next3.equals(str5)) {
                                    b12 = 5;
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                }
                                obj4 = obj6;
                                str17 = str42;
                                str18 = str40;
                                break;
                            case -908189618:
                                if (next3.equals(str6)) {
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                    b12 = 6;
                                } else {
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                }
                                break;
                            case -908189617:
                                if (next3.equals(str7)) {
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                    b12 = 7;
                                } else {
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                }
                                break;
                            case -40300674:
                                if (next3.equals("rotation")) {
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                    b12 = 8;
                                } else {
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                }
                                break;
                            case -4379043:
                                if (next3.equals("elevation")) {
                                    b13 = 9;
                                    b12 = b13;
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                }
                                obj4 = obj6;
                                str17 = str42;
                                str18 = str40;
                                break;
                            case 37232917:
                                if (next3.equals("transitionPathRotate")) {
                                    b13 = 10;
                                    b12 = b13;
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                }
                                obj4 = obj6;
                                str17 = str42;
                                str18 = str40;
                                break;
                            case 92909918:
                                if (next3.equals("alpha")) {
                                    b13 = 11;
                                    b12 = b13;
                                    obj4 = obj6;
                                    str17 = str42;
                                    str18 = str40;
                                }
                                obj4 = obj6;
                                str17 = str42;
                                str18 = str40;
                                break;
                            default:
                                obj4 = obj6;
                                str17 = str42;
                                str18 = str40;
                                break;
                        }
                        switch (b12) {
                            case 0:
                                gVar2 = new AbstractC18231e.g();
                                abstractC7588o = gVar2;
                                break;
                            case 1:
                                gVar2 = new AbstractC18231e.h();
                                abstractC7588o = gVar2;
                                break;
                            case 2:
                                gVar2 = new AbstractC18231e.k();
                                abstractC7588o = gVar2;
                                break;
                            case 3:
                                gVar2 = new AbstractC18231e.l();
                                abstractC7588o = gVar2;
                                break;
                            case 4:
                                gVar2 = new AbstractC18231e.m();
                                abstractC7588o = gVar2;
                                break;
                            case 5:
                                AbstractC18231e.e eVar = new AbstractC18231e.e();
                                str45 = str45;
                                eVar.f58608i = false;
                                abstractC7588o = eVar;
                                break;
                            case 6:
                                iVar2 = new AbstractC18231e.i();
                                str45 = str45;
                                abstractC7588o = iVar2;
                                break;
                            case 7:
                                iVar2 = new AbstractC18231e.j();
                                str45 = str45;
                                abstractC7588o = iVar2;
                                break;
                            case 8:
                                iVar2 = new AbstractC18231e.f();
                                str45 = str45;
                                abstractC7588o = iVar2;
                                break;
                            case 9:
                                iVar2 = new AbstractC18231e.c();
                                str45 = str45;
                                abstractC7588o = iVar2;
                                break;
                            case 10:
                                iVar2 = new AbstractC18231e.d();
                                str45 = str45;
                                abstractC7588o = iVar2;
                                break;
                            case 11:
                                iVar2 = new AbstractC18231e.a();
                                str45 = str45;
                                abstractC7588o = iVar2;
                                break;
                            default:
                                str45 = str45;
                                abstractC7588o = null;
                                break;
                        }
                    } else {
                        SparseArray<C8837a> sparseArray2 = new SparseArray<>();
                        it = it7;
                        String str49 = next3.split(str45)[1];
                        for (AbstractC18361d abstractC18361d4 : arrayList4) {
                            String str50 = str44;
                            HashMap<String, Integer> map6 = map4;
                            HashMap<String, C8837a> map7 = abstractC18361d4.f59009d;
                            if (map7 != null && (c8837a2 = map7.get(str49)) != null) {
                                sparseArray2.append(abstractC18361d4.f59006a, c8837a2);
                            }
                            str44 = str50;
                            map4 = map6;
                        }
                        map = map4;
                        str16 = str44;
                        AbstractC18231e.b bVar3 = new AbstractC18231e.b();
                        bVar3.f58605k = new SparseArray<>();
                        bVar3.f58603i = next3.split(str45)[1];
                        bVar3.f58604j = sparseArray2;
                        abstractC7588o = bVar3;
                        str45 = str45;
                        obj4 = obj6;
                        str17 = str42;
                        str18 = str40;
                    }
                    if (abstractC7588o != null) {
                        abstractC7588o.f25827f = next3;
                        this.f59147x.put(next3, (AbstractC18231e) abstractC7588o);
                    }
                    str40 = str18;
                    str42 = str17;
                    obj6 = obj4;
                    str45 = str45;
                    map4 = map;
                    it7 = it;
                    str44 = str16;
                }
            }
            HashMap<String, Integer> map8 = map4;
            str8 = str44;
            obj = obj6;
            str9 = str42;
            str10 = str40;
            if (arrayList4 != null) {
                for (AbstractC18361d abstractC18361d5 : arrayList4) {
                    if (abstractC18361d5 instanceof C18367j) {
                        ((C18367j) abstractC18361d5).m24473g(this.f59147x);
                    }
                }
            }
            for (Iterator<String> it8 = this.f59147x.keySet().iterator(); it8.hasNext(); it8 = it8) {
                String next4 = it8.next();
                HashMap<String, Integer> map9 = map8;
                map8 = map9;
                this.f59147x.get(next4).mo10089c(map9.containsKey(next4) ? map9.get(next4).intValue() : 0);
            }
        }
        int size = arrayList2.size();
        int i18 = size + 2;
        C18375r[] c18375rArr2 = new C18375r[i18];
        c18375rArr2[0] = c18375r2;
        c18375rArr2[size + 1] = c18375r;
        if (arrayList2.size() > 0) {
            c18375rArr = c18375rArr2;
            obj2 = obj;
            if (this.f59128e == -1) {
                this.f59128e = 0;
            }
        } else {
            obj2 = obj;
            c18375rArr = c18375rArr2;
        }
        Iterator<C18375r> it9 = arrayList2.iterator();
        int i19 = 1;
        while (it9.hasNext()) {
            c18375rArr[i19] = it9.next();
            i19++;
        }
        HashSet hashSet18 = new HashSet();
        Iterator<String> it10 = c18375r.f59254H.keySet().iterator();
        while (it10.hasNext()) {
            String next5 = it10.next();
            String str51 = str9;
            Iterator<String> it11 = it10;
            C18375r c18375r11 = c18375r2;
            if (c18375r11.f59254H.containsKey(next5)) {
                c18375r2 = c18375r11;
                hashSet4 = hashSet2;
                if (!hashSet4.contains(str8 + next5)) {
                    hashSet18.add(next5);
                }
            } else {
                c18375r2 = c18375r11;
                hashSet4 = hashSet2;
            }
            hashSet2 = hashSet4;
            str9 = str51;
            it10 = it11;
        }
        String str52 = str9;
        String[] strArr = (String[]) hashSet18.toArray(new String[0]);
        this.f59141r = strArr;
        this.f59142s = new int[strArr.length];
        int i20 = 0;
        while (true) {
            String[] strArr2 = this.f59141r;
            if (i20 < strArr2.length) {
                String str53 = strArr2[i20];
                this.f59142s[i20] = 0;
                for (int i21 = 0; i21 < i18; i21++) {
                    if (c18375rArr[i21].f59254H.containsKey(str53) && (c8837a = c18375rArr[i21].f59254H.get(str53)) != null) {
                        int[] iArr = this.f59142s;
                        iArr[i20] = c8837a.m11550c() + iArr[i20];
                        i20++;
                    }
                }
                i20++;
            } else {
                boolean z10 = c18375rArr[0].f59267k != -1;
                int length = 18 + strArr2.length;
                boolean[] zArr = new boolean[length];
                int i22 = 1;
                while (i22 < i18) {
                    boolean z11 = z10;
                    C18375r c18375r12 = c18375rArr[i22];
                    boolean[] zArr2 = zArr;
                    C18375r c18375r13 = c18375rArr[i22 - 1];
                    int i23 = i22;
                    String str54 = str10;
                    boolean zM24520e = C18375r.m24520e(c18375r12.f59262e, c18375r13.f59262e);
                    boolean zM24520e2 = C18375r.m24520e(c18375r12.f59263f, c18375r13.f59263f);
                    zArr2[0] = zArr2[0] | C18375r.m24520e(c18375r12.f59261d, c18375r13.f59261d);
                    boolean z12 = zM24520e | zM24520e2 | z11;
                    zArr2[1] = zArr2[1] | z12;
                    zArr2[2] = zArr2[2] | z12;
                    zArr2[3] = zArr2[3] | C18375r.m24520e(c18375r12.f59264g, c18375r13.f59264g);
                    zArr2[4] = zArr2[4] | C18375r.m24520e(c18375r12.f59265h, c18375r13.f59265h);
                    i22 = i23 + 1;
                    z10 = z11;
                    zArr = zArr2;
                    str10 = str54;
                }
                String str55 = str10;
                boolean[] zArr3 = zArr;
                int i24 = 0;
                for (int i25 = 1; i25 < length; i25++) {
                    if (zArr3[i25]) {
                        i24++;
                    }
                }
                this.f59138o = new int[i24];
                int iMax = Math.max(2, i24);
                this.f59139p = new double[iMax];
                this.f59140q = new double[iMax];
                int i26 = 0;
                for (int i27 = 1; i27 < length; i27++) {
                    if (zArr3[i27]) {
                        this.f59138o[i26] = i27;
                        i26++;
                    }
                }
                int[] iArr2 = {i18, this.f59138o.length};
                Class cls = Double.TYPE;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
                double[] dArr2 = new double[i18];
                int i28 = 0;
                while (i28 < i18) {
                    C18375r c18375r14 = c18375rArr[i28];
                    double[] dArr3 = dArr[i28];
                    int i29 = i28;
                    int[] iArr3 = this.f59138o;
                    String str56 = str3;
                    float[] fArr = {c18375r14.f59261d, c18375r14.f59262e, c18375r14.f59263f, c18375r14.f59264g, c18375r14.f59265h, c18375r14.f59266j};
                    int i30 = 0;
                    int i31 = 0;
                    while (i30 < iArr3.length) {
                        int i32 = iArr3[i30];
                        int i33 = i30;
                        if (i32 < 6) {
                            dArr3[i31] = fArr[i32];
                            i31++;
                        }
                        i30 = i33 + 1;
                        iArr3 = iArr3;
                        str4 = str4;
                    }
                    dArr2[i29] = c18375rArr[i29].f59260c;
                    i28 = i29 + 1;
                    str3 = str56;
                    str4 = str4;
                }
                String str57 = str3;
                String str58 = str4;
                int i34 = 0;
                while (true) {
                    int[] iArr4 = this.f59138o;
                    if (i34 < iArr4.length) {
                        if (iArr4[i34] < 6) {
                            String strM3847a = C2446B.m3847a(new StringBuilder(), C18375r.f59253T[this.f59138o[i34]], " [");
                            int i35 = 0;
                            while (i35 < i18) {
                                StringBuilder sbM2562c = C1491f.m2562c(strM3847a);
                                int i36 = i34;
                                sbM2562c.append(dArr[i35][i36]);
                                strM3847a = sbM2562c.toString();
                                i35++;
                                i34 = i36;
                                str6 = str6;
                            }
                        }
                        i34++;
                        str6 = str6;
                    } else {
                        String str59 = str6;
                        this.f59133j = new AbstractC7575b[this.f59141r.length + 1];
                        int i37 = 0;
                        while (true) {
                            String[] strArr3 = this.f59141r;
                            if (i37 >= strArr3.length) {
                                String str60 = str7;
                                this.f59133j[0] = AbstractC7575b.m10066a(this.f59128e, dArr2, dArr);
                                if (c18375rArr[0].f59267k != -1) {
                                    int[] iArr5 = new int[i18];
                                    double[] dArr4 = new double[i18];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i18, 2);
                                    int i38 = 0;
                                    while (i38 < i18) {
                                        C18375r c18375r15 = c18375rArr[i38];
                                        iArr5[i38] = c18375r15.f59267k;
                                        dArr4[i38] = c18375r15.f59260c;
                                        double[] dArr6 = dArr5[i38];
                                        dArr6[0] = c18375r15.f59262e;
                                        dArr6[1] = c18375r15.f59263f;
                                        i38++;
                                        i18 = i18;
                                    }
                                    this.f59134k = new C7574a(iArr5, dArr4, dArr5);
                                }
                                this.f59149z = new HashMap<>();
                                if (arrayList4 != null) {
                                    Iterator<String> it12 = hashSet.iterator();
                                    float fM24484c = Float.NaN;
                                    while (it12.hasNext()) {
                                        String next6 = it12.next();
                                        if (next6.startsWith("CUSTOM")) {
                                            bVar = new AbstractC18229c.b();
                                            obj3 = obj2;
                                            str11 = str52;
                                            str12 = str55;
                                            str13 = str57;
                                            str14 = str58;
                                            str59 = str59;
                                        } else {
                                            switch (next6.hashCode()) {
                                                case -1249320806:
                                                    obj3 = obj2;
                                                    str11 = str52;
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    b10 = next6.equals(obj3) ? (byte) 0 : (byte) -1;
                                                    break;
                                                case -1249320805:
                                                    str11 = str52;
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    if (next6.equals(str11)) {
                                                        obj3 = obj2;
                                                        b10 = 1;
                                                    } else {
                                                        obj3 = obj2;
                                                    }
                                                    break;
                                                case -1225497657:
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    obj3 = obj2;
                                                    if (next6.equals(str12)) {
                                                        str11 = str52;
                                                        b10 = 2;
                                                    } else {
                                                        str11 = str52;
                                                    }
                                                    break;
                                                case -1225497656:
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    if (next6.equals(str13)) {
                                                        b10 = 3;
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                    } else {
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                    }
                                                    break;
                                                case -1225497655:
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    if (next6.equals(str14)) {
                                                        b10 = 4;
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                    } else {
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                    }
                                                    break;
                                                case -1001078227:
                                                    str59 = str59;
                                                    str15 = str60;
                                                    if (next6.equals(str5)) {
                                                        b10 = 5;
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                    } else {
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                    }
                                                    break;
                                                case -908189618:
                                                    str59 = str59;
                                                    str15 = str60;
                                                    if (next6.equals(str59)) {
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                        b10 = 6;
                                                    } else {
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                    }
                                                    break;
                                                case -908189617:
                                                    str15 = str60;
                                                    obj3 = obj2;
                                                    str11 = str52;
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    if (next6.equals(str15)) {
                                                        str59 = str59;
                                                        b10 = 7;
                                                    } else {
                                                        str59 = str59;
                                                    }
                                                    break;
                                                case -797520672:
                                                    if (next6.equals("waveVariesBy")) {
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                        str59 = str59;
                                                        str15 = str60;
                                                        b10 = 8;
                                                    } else {
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                        str59 = str59;
                                                        str15 = str60;
                                                    }
                                                    break;
                                                case -40300674:
                                                    if (next6.equals("rotation")) {
                                                        b11 = 9;
                                                        b10 = b11;
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                        str59 = str59;
                                                        str15 = str60;
                                                    }
                                                    obj3 = obj2;
                                                    str11 = str52;
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    break;
                                                case -4379043:
                                                    if (next6.equals("elevation")) {
                                                        b11 = 10;
                                                        b10 = b11;
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                        str59 = str59;
                                                        str15 = str60;
                                                    }
                                                    obj3 = obj2;
                                                    str11 = str52;
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    break;
                                                case 37232917:
                                                    if (next6.equals("transitionPathRotate")) {
                                                        b11 = 11;
                                                        b10 = b11;
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                        str59 = str59;
                                                        str15 = str60;
                                                    }
                                                    obj3 = obj2;
                                                    str11 = str52;
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    break;
                                                case 92909918:
                                                    if (next6.equals("alpha")) {
                                                        b11 = 12;
                                                        b10 = b11;
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                        str59 = str59;
                                                        str15 = str60;
                                                    }
                                                    obj3 = obj2;
                                                    str11 = str52;
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    break;
                                                case 156108012:
                                                    if (next6.equals("waveOffset")) {
                                                        b11 = 13;
                                                        b10 = b11;
                                                        obj3 = obj2;
                                                        str11 = str52;
                                                        str12 = str55;
                                                        str13 = str57;
                                                        str14 = str58;
                                                        str59 = str59;
                                                        str15 = str60;
                                                    }
                                                    obj3 = obj2;
                                                    str11 = str52;
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    break;
                                                default:
                                                    obj3 = obj2;
                                                    str11 = str52;
                                                    str12 = str55;
                                                    str13 = str57;
                                                    str14 = str58;
                                                    str59 = str59;
                                                    str15 = str60;
                                                    break;
                                            }
                                            switch (b10) {
                                                case 0:
                                                    it12 = it12;
                                                    str60 = str15;
                                                    gVar = new AbstractC18229c.g();
                                                    break;
                                                case 1:
                                                    it12 = it12;
                                                    str60 = str15;
                                                    gVar = new AbstractC18229c.h();
                                                    break;
                                                case 2:
                                                    it12 = it12;
                                                    str60 = str15;
                                                    gVar = new AbstractC18229c.k();
                                                    break;
                                                case 3:
                                                    it12 = it12;
                                                    str60 = str15;
                                                    gVar = new AbstractC18229c.l();
                                                    break;
                                                case 4:
                                                    it12 = it12;
                                                    str60 = str15;
                                                    gVar = new AbstractC18229c.m();
                                                    break;
                                                case 5:
                                                    it12 = it12;
                                                    AbstractC18229c.e eVar2 = new AbstractC18229c.e();
                                                    str60 = str15;
                                                    eVar2.f58599g = false;
                                                    gVar = eVar2;
                                                    break;
                                                case 6:
                                                    iVar = new AbstractC18229c.i();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 7:
                                                    iVar = new AbstractC18229c.j();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 8:
                                                    iVar = new AbstractC18229c.a();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 9:
                                                    iVar = new AbstractC18229c.f();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 10:
                                                    iVar = new AbstractC18229c.c();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 11:
                                                    iVar = new AbstractC18229c.d();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 12:
                                                    iVar = new AbstractC18229c.a();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 13:
                                                    iVar = new AbstractC18229c.a();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                default:
                                                    str60 = str15;
                                                    bVar = null;
                                                    break;
                                            }
                                            if (gVar != null) {
                                                if (gVar.f25764e == 1 && Float.isNaN(fM24484c)) {
                                                    fM24484c = m24484c();
                                                }
                                                gVar.f25761b = next6;
                                                this.f59149z.put(next6, gVar);
                                            }
                                            str57 = str13;
                                            str55 = str12;
                                            str58 = str14;
                                            str52 = str11;
                                            obj2 = obj3;
                                        }
                                        gVar = bVar;
                                        if (gVar != null) {
                                            if (gVar.f25764e == 1) {
                                                fM24484c = m24484c();
                                            }
                                            gVar.f25761b = next6;
                                            this.f59149z.put(next6, gVar);
                                        }
                                        str57 = str13;
                                        str55 = str12;
                                        str58 = str14;
                                        str52 = str11;
                                        obj2 = obj3;
                                    }
                                    for (AbstractC18361d abstractC18361d6 : arrayList4) {
                                        if (abstractC18361d6 instanceof C18363f) {
                                            ((C18363f) abstractC18361d6).m24470g(this.f59149z);
                                        }
                                    }
                                    Iterator<AbstractC18229c> it13 = this.f59149z.values().iterator();
                                    while (it13.hasNext()) {
                                        it13.next().m10074c();
                                    }
                                    return;
                                }
                                return;
                            }
                            String str61 = strArr3[i37];
                            int i39 = i37;
                            double[][] dArr7 = null;
                            int i40 = 0;
                            int i41 = 0;
                            double[] dArr8 = null;
                            while (i40 < i18) {
                                int i42 = i40;
                                if (c18375rArr[i42].f59254H.containsKey(str61)) {
                                    if (dArr7 == null) {
                                        dArr8 = new double[i18];
                                        C8837a c8837a4 = c18375rArr[i42].f59254H.get(str61);
                                        dArr7 = (double[][]) Array.newInstance((Class<?>) cls, i18, c8837a4 == null ? 0 : c8837a4.m11550c());
                                    }
                                    C18375r c18375r16 = c18375rArr[i42];
                                    double[][] dArr9 = dArr7;
                                    dArr8[i41] = c18375r16.f59260c;
                                    double[] dArr10 = dArr9[i41];
                                    C8837a c8837a5 = c18375r16.f59254H.get(str61);
                                    if (c8837a5 != null) {
                                        if (c8837a5.m11550c() == 1) {
                                            dArr10[0] = c8837a5.m11548a();
                                        } else {
                                            int iM11550c = c8837a5.m11550c();
                                            float[] fArr2 = new float[iM11550c];
                                            c8837a5.m11549b(fArr2);
                                            int i43 = 0;
                                            int i44 = 0;
                                            while (i43 < iM11550c) {
                                                dArr10[i44] = fArr2[i43];
                                                i43++;
                                                i44++;
                                                iM11550c = iM11550c;
                                            }
                                        }
                                    }
                                    i41++;
                                    dArr7 = dArr9;
                                }
                                i40 = i42 + 1;
                                str7 = str7;
                            }
                            int i45 = i39 + 1;
                            this.f59133j[i45] = AbstractC7575b.m10066a(this.f59128e, Arrays.copyOf(dArr8, i41), (double[][]) Arrays.copyOf(dArr7, i41));
                            i37 = i45;
                            str7 = str7;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(" start: x: ");
        C18375r c18375r = this.f59129f;
        sb2.append(c18375r.f59262e);
        sb2.append(" y: ");
        sb2.append(c18375r.f59263f);
        sb2.append(" end: x: ");
        C18375r c18375r2 = this.f59130g;
        sb2.append(c18375r2.f59262e);
        sb2.append(" y: ");
        sb2.append(c18375r2.f59263f);
        return sb2.toString();
    }
}
