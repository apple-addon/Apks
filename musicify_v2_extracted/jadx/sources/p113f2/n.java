package p113f2;

import G3.f;
import I6.P;
import J3.B;
import M0.k;
import X1.a;
import X1.b;
import X1.j;
import X1.o;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.C;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p092e2.c;
import p092e2.d;
import p092e2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public k[] f57587A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f57596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57597c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b[] f57604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f57605k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f57608o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double[] f57609p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double[] f57610q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String[] f57611r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f57612s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public HashMap<String, e> f57616x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public HashMap<String, d> f57617y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public HashMap<String, c> f57618z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f57595a = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f57598d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57599e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f57600f = new r();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f57601g = new r();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f57602h = new l();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f57603i = new l();
    public float l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f57606m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f57607n = 1.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float[] f57613t = new float[4];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList<r> f57614u = new ArrayList<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float[] f57615v = new float[1];
    public final ArrayList<d> w = new ArrayList<>();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f57588B = -1;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f57589C = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public View f57590D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f57591E = -1;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f57592F = Float.NaN;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Interpolator f57593G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f57594H = false;

    public n(View view) {
        this.f57596b = view;
        this.f57597c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).getClass();
        }
    }

    public static void f(Rect rect, Rect rect2, int i10, int i11, int i12) {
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

    public final float a(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f57607n;
            if (f12 != 1.0d) {
                float f13 = this.f57606m;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        X1.c cVar = this.f57600f.f57725a;
        float f14 = Float.NaN;
        for (r rVar : this.f57614u) {
            X1.c cVar2 = rVar.f57725a;
            if (cVar2 != null) {
                float f15 = rVar.f57727c;
                if (f15 < f10) {
                    cVar = cVar2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = rVar.f57727c;
                }
            }
        }
        if (cVar == null) {
            return f10;
        }
        float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
        double d10 = (f10 - f11) / f16;
        float fA = (((float) cVar.a(d10)) * f16) + f11;
        if (fArr != null) {
            fArr[0] = (float) cVar.b(d10);
        }
        return fA;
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
    public final void b(double r24, float[] r26, float[] r27) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p113f2.n.b(double, float[], float[]):void");
    }

    public final float c() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double dA = f11;
            X1.c cVar = this.f57600f.f57725a;
            float f12 = Float.NaN;
            float f13 = 0.0f;
            for (r rVar : this.f57614u) {
                X1.c cVar2 = rVar.f57725a;
                float f14 = f10;
                if (cVar2 != null) {
                    float f15 = rVar.f57727c;
                    if (f15 < f11) {
                        f13 = f15;
                        cVar = cVar2;
                    } else if (Float.isNaN(f12)) {
                        f12 = rVar.f57727c;
                    }
                }
                f10 = f14;
            }
            float f16 = f10;
            if (cVar != null) {
                if (Float.isNaN(f12)) {
                    f12 = 1.0f;
                }
                float f17 = f12 - f13;
                dA = (((float) cVar.a((f11 - f13) / f17)) * f17) + f13;
            }
            this.f57604j[0].c(dA, this.f57609p);
            float f18 = fHypot;
            int i11 = i10;
            this.f57600f.g(dA, this.f57608o, this.f57609p, fArr, 0);
            fHypot = i11 > 0 ? (float) (Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0])) + ((double) f18)) : f18;
            d10 = fArr[0];
            d11 = fArr[1];
            i10 = i11 + 1;
            f10 = f16;
        }
        return fHypot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(float f10, long j10, k kVar, View view) {
        boolean zE;
        boolean z10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        e.d dVar = null;
        float fA = a(f10, null);
        int i10 = this.f57591E;
        if (i10 != -1) {
            float f17 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fA / f17)) * f17;
            float f18 = (fA % f17) / f17;
            if (!Float.isNaN(this.f57592F)) {
                f18 = (f18 + this.f57592F) % 1.0f;
            }
            Interpolator interpolator = this.f57593G;
            fA = ((interpolator != null ? interpolator.getInterpolation(f18) : ((double) f18) > 0.5d ? 1.0f : 0.0f) * f17) + fFloor;
        }
        HashMap<String, d> map = this.f57617y;
        if (map != null) {
            Iterator<d> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().d(view, fA);
            }
        }
        HashMap<String, e> map2 = this.f57616x;
        if (map2 != null) {
            e.d dVar2 = null;
            zE = false;
            for (e eVar : map2.values()) {
                if (eVar instanceof e.d) {
                    dVar2 = (e.d) eVar;
                } else {
                    zE |= eVar.e(fA, j10, kVar, view);
                }
            }
            dVar = dVar2;
        } else {
            zE = false;
        }
        b[] bVarArr = this.f57604j;
        r rVar = this.f57600f;
        if (bVarArr != null) {
            double d10 = fA;
            bVarArr[0].c(d10, this.f57609p);
            this.f57604j[0].e(d10, this.f57610q);
            a aVar = this.f57605k;
            if (aVar != null) {
                double[] dArr = this.f57609p;
                f11 = 1.0f;
                if (dArr.length > 0) {
                    aVar.c(d10, dArr);
                    this.f57605k.e(d10, this.f57610q);
                }
            } else {
                f11 = 1.0f;
            }
            if (this.f57594H) {
                zE = zE;
                d10 = d10;
                f12 = 2.0f;
            } else {
                int[] iArr = this.f57608o;
                double[] dArr2 = this.f57609p;
                f12 = 2.0f;
                double[] dArr3 = this.f57610q;
                boolean z11 = this.f57598d;
                float f19 = rVar.f57729e;
                float f20 = rVar.f57730f;
                float f21 = rVar.f57731g;
                int i11 = 1;
                float f22 = rVar.f57732h;
                if (iArr.length != 0) {
                    f13 = f20;
                    if (rVar.f57723M.length <= iArr[iArr.length - 1]) {
                        int i12 = iArr[iArr.length - 1] + 1;
                        rVar.f57723M = new double[i12];
                        rVar.f57724Q = new double[i12];
                    }
                } else {
                    f13 = f20;
                }
                Arrays.fill(rVar.f57723M, Double.NaN);
                for (int i13 = 0; i13 < iArr.length; i13++) {
                    double[] dArr4 = rVar.f57723M;
                    int i14 = iArr[i13];
                    dArr4[i14] = dArr2[i13];
                    rVar.f57724Q[i14] = dArr3[i13];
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
                    double[] dArr5 = rVar.f57723M;
                    f14 = f22;
                    if (i15 >= dArr5.length) {
                        break;
                    }
                    if (Double.isNaN(dArr5[i15])) {
                        f16 = f19;
                    } else {
                        f16 = f19;
                        float f30 = (float) (Double.isNaN(rVar.f57723M[i15]) ? 0.0d : rVar.f57723M[i15] + 0.0d);
                        float f31 = (float) rVar.f57724Q[i15];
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
                n nVar = rVar.f57736y;
                if (nVar != null) {
                    float[] fArr = new float[2];
                    float[] fArr2 = new float[2];
                    nVar.b(d10, fArr, fArr2);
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
                if (view instanceof c) {
                    ((c) view).a();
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
                        view.measure(View.MeasureSpec.makeMeasureSpec(i20, C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(i21, C.BUFFER_FLAG_ENCRYPTED));
                    }
                    view.layout(i16, i17, i18, i19);
                }
                this.f57598d = false;
            }
            if (this.f57589C != -1) {
                if (this.f57590D == null) {
                    this.f57590D = ((View) view.getParent()).findViewById(this.f57589C);
                }
                View view2 = this.f57590D;
                if (view2 != null) {
                    float bottom = (this.f57590D.getBottom() + view2.getTop()) / f12;
                    float right = (this.f57590D.getRight() + this.f57590D.getLeft()) / f12;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        float left = right - view.getLeft();
                        float top = bottom - view.getTop();
                        view.setPivotX(left);
                        view.setPivotY(top);
                    }
                }
            }
            HashMap<String, d> map3 = this.f57617y;
            if (map3 != null) {
                for (d dVar3 : map3.values()) {
                    if (dVar3 instanceof d.C0666d) {
                        double[] dArr6 = this.f57610q;
                        if (dArr6.length > 1) {
                            view.setRotation(((d.C0666d) dVar3).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
            }
            if (dVar != 0) {
                double[] dArr7 = this.f57610q;
                double d16 = dArr7[0];
                double d17 = dArr7[1];
                e.d dVar4 = dVar;
                view.setRotation(dVar4.d(fA, j10, kVar, view) + ((float) Math.toDegrees(Math.atan2(d17, d16))));
                z10 = zE | dVar4.f25484h;
            } else {
                z10 = zE;
            }
            int i22 = 1;
            while (true) {
                b[] bVarArr2 = this.f57604j;
                if (i22 >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i22];
                float[] fArr3 = this.f57613t;
                bVar.d(d10, fArr3);
                p092e2.a.b(rVar.f57721H.get(this.f57611r[i22 - 1]), view, fArr3);
                i22++;
            }
            l lVar = this.f57602h;
            if (lVar.f57575b == 0) {
                if (fA <= 0.0f) {
                    view.setVisibility(lVar.f57576c);
                } else {
                    l lVar2 = this.f57603i;
                    if (fA >= f11) {
                        view.setVisibility(lVar2.f57576c);
                    } else if (lVar2.f57576c != lVar.f57576c) {
                        view.setVisibility(0);
                    }
                }
            }
            if (this.f57587A != null) {
                int i23 = 0;
                while (true) {
                    k[] kVarArr = this.f57587A;
                    if (i23 >= kVarArr.length) {
                        break;
                    }
                    kVarArr[i23].g(view, fA);
                    i23++;
                }
            }
        } else {
            boolean z12 = zE;
            float f40 = rVar.f57729e;
            r rVar2 = this.f57601g;
            float fA2 = P.a(rVar2.f57729e, f40, fA, f40);
            float f41 = rVar.f57730f;
            float fA3 = P.a(rVar2.f57730f, f41, fA, f41);
            float f42 = rVar.f57731g;
            float f43 = rVar2.f57731g;
            float fA4 = P.a(f43, f42, fA, f42);
            float f44 = rVar.f57732h;
            float f45 = rVar2.f57732h;
            float f46 = fA2 + 0.5f;
            int i24 = (int) f46;
            float f47 = fA3 + 0.5f;
            int i25 = (int) f47;
            int i26 = (int) (f46 + fA4);
            int iA = (int) (f47 + P.a(f45, f44, fA, f44));
            int i27 = i26 - i24;
            int i28 = iA - i25;
            if (f43 != f42 || f45 != f44 || this.f57598d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i27, C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(i28, C.BUFFER_FLAG_ENCRYPTED));
                this.f57598d = false;
            }
            view.layout(i24, i25, i26, iA);
            z10 = z12;
        }
        HashMap<String, c> map4 = this.f57618z;
        if (map4 != null) {
            for (c cVar : map4.values()) {
                if (cVar instanceof c.d) {
                    double[] dArr8 = this.f57610q;
                    view.setRotation(((c.d) cVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    cVar.d(view, fA);
                }
            }
        }
        return z10;
    }

    public final void e(r rVar) {
        rVar.n((int) this.f57596b.getX(), (int) this.f57596b.getY(), this.f57596b.getWidth(), this.f57596b.getHeight());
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
    public final void g(int i10, int i11) {
        String str;
        String str2;
        ArrayList arrayList;
        HashSet<String> hashSet;
        HashSet<String> hashSet2;
        ArrayList<r> arrayList2;
        r rVar;
        r rVar2;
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
        r[] rVarArr;
        Object obj3;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        byte b10;
        byte b11;
        c iVar;
        c bVar;
        c gVar;
        androidx.constraintlayout.widget.a aVar;
        HashSet<String> hashSet4;
        Iterator<String> it;
        HashMap<String, Integer> map;
        String str16;
        Object obj4;
        String str17;
        String str18;
        byte b12;
        byte b13;
        o gVar2;
        o oVar;
        o iVar2;
        androidx.constraintlayout.widget.a aVar2;
        Integer num;
        HashSet<String> hashSet5;
        ArrayList<r> arrayList3;
        HashSet<String> hashSet6;
        Iterator<String> it2;
        HashSet<String> hashSet7;
        r rVar3;
        r rVar4;
        Object obj5;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        byte b14;
        byte b15;
        j kVar;
        j iVar3;
        androidx.constraintlayout.widget.a aVar3;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        r rVar5;
        HashSet<String> hashSet8;
        HashSet<String> hashSet9;
        HashMap<String, Integer> map2;
        float fMin;
        float fA;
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
        int i12 = this.f57588B;
        HashSet<String> hashSet14 = hashSet12;
        r rVar6 = this.f57600f;
        if (i12 != -1) {
            rVar6.f57734k = i12;
        }
        l lVar = this.f57602h;
        float f10 = lVar.f57574a;
        r rVar7 = rVar6;
        l lVar2 = this.f57603i;
        if (l.g(f10, lVar2.f57574a)) {
            hashSet11.add("alpha");
        }
        if (l.g(lVar.f57577d, lVar2.f57577d)) {
            hashSet11.add("elevation");
        }
        int i13 = lVar.f57576c;
        int i14 = lVar2.f57576c;
        if (i13 != i14 && lVar.f57575b == 0 && (i13 == 0 || i14 == 0)) {
            hashSet11.add("alpha");
        }
        if (l.g(lVar.f57578e, lVar2.f57578e)) {
            hashSet11.add("rotation");
        }
        if (!Float.isNaN(lVar.f57571L) || !Float.isNaN(lVar2.f57571L)) {
            hashSet11.add("transitionPathRotate");
        }
        if (!Float.isNaN(lVar.f57572M) || !Float.isNaN(lVar2.f57572M)) {
            hashSet11.add("progress");
        }
        if (l.g(lVar.f57579f, lVar2.f57579f)) {
            hashSet11.add("rotationX");
        }
        if (l.g(lVar.f57580g, lVar2.f57580g)) {
            hashSet11.add("rotationY");
        }
        if (l.g(lVar.f57583k, lVar2.f57583k)) {
            hashSet11.add("transformPivotX");
        }
        if (l.g(lVar.l, lVar2.l)) {
            hashSet11.add("transformPivotY");
        }
        if (l.g(lVar.f57581h, lVar2.f57581h)) {
            hashSet11.add("scaleX");
        }
        if (l.g(lVar.f57582j, lVar2.f57582j)) {
            hashSet11.add("scaleY");
        }
        if (l.g(lVar.f57584x, lVar2.f57584x)) {
            hashSet11.add("translationX");
        }
        if (l.g(lVar.f57585y, lVar2.f57585y)) {
            hashSet11.add("translationY");
        }
        if (l.g(lVar.f57570H, lVar2.f57570H)) {
            str = "translationZ";
            hashSet11.add(str);
        } else {
            str = "translationZ";
        }
        ArrayList<d> arrayList4 = this.w;
        r rVar8 = this.f57601g;
        ArrayList<r> arrayList5 = this.f57614u;
        Object obj6 = "rotationX";
        if (arrayList4 != null) {
            ArrayList arrayList6 = null;
            for (d dVar : arrayList4) {
                String str37 = str35;
                if (dVar instanceof h) {
                    h hVar = (h) dVar;
                    r rVar9 = new r();
                    str27 = str32;
                    rVar9.f57726b = 0;
                    rVar9.f57733j = Float.NaN;
                    rVar9.f57734k = -1;
                    rVar9.l = -1;
                    rVar9.f57735x = Float.NaN;
                    rVar9.f57736y = null;
                    rVar9.f57721H = new LinkedHashMap<>();
                    rVar9.f57722L = 0;
                    str26 = str31;
                    rVar9.f57723M = new double[18];
                    rVar9.f57724Q = new double[18];
                    rVar5 = rVar7;
                    str25 = str;
                    if (rVar5.l != -1) {
                        float f11 = hVar.f57485a / 100.0f;
                        rVar9.f57727c = f11;
                        rVar9.f57726b = hVar.f57526h;
                        rVar9.f57722L = hVar.f57532o;
                        float f12 = Float.isNaN(hVar.f57527i) ? f11 : hVar.f57527i;
                        str30 = str36;
                        float f13 = Float.isNaN(hVar.f57528j) ? f11 : hVar.f57528j;
                        str29 = str34;
                        float f14 = rVar8.f57731g;
                        float f15 = rVar5.f57731g;
                        float f16 = f14 - f15;
                        float f17 = rVar8.f57732h;
                        float f18 = rVar5.f57732h;
                        rVar9.f57728d = rVar9.f57727c;
                        rVar9.f57731g = (int) ((f16 * f12) + f15);
                        rVar9.f57732h = (int) (((f17 - f18) * f13) + f18);
                        int i15 = hVar.f57532o;
                        str28 = str33;
                        if (i15 == 1) {
                            float f19 = Float.isNaN(hVar.f57529k) ? f11 : hVar.f57529k;
                            float f20 = rVar8.f57729e;
                            float f21 = rVar5.f57729e;
                            rVar9.f57729e = P.a(f20, f21, f19, f21);
                            if (!Float.isNaN(hVar.l)) {
                                f11 = hVar.l;
                            }
                            float f22 = rVar8.f57730f;
                            float f23 = rVar5.f57730f;
                            rVar9.f57730f = P.a(f22, f23, f11, f23);
                        } else if (i15 != 2) {
                            float f24 = Float.isNaN(hVar.f57529k) ? f11 : hVar.f57529k;
                            float f25 = rVar8.f57729e;
                            float f26 = rVar5.f57729e;
                            rVar9.f57729e = P.a(f25, f26, f24, f26);
                            if (!Float.isNaN(hVar.l)) {
                                f11 = hVar.l;
                            }
                            float f27 = rVar8.f57730f;
                            float f28 = rVar5.f57730f;
                            rVar9.f57730f = P.a(f27, f28, f11, f28);
                        } else {
                            if (Float.isNaN(hVar.f57529k)) {
                                float f29 = rVar8.f57729e;
                                float f30 = rVar5.f57729e;
                                fMin = P.a(f29, f30, f11, f30);
                            } else {
                                fMin = Math.min(f13, f12) * hVar.f57529k;
                            }
                            rVar9.f57729e = fMin;
                            if (Float.isNaN(hVar.l)) {
                                float f31 = rVar8.f57730f;
                                float f32 = rVar5.f57730f;
                                fA = P.a(f31, f32, f11, f32);
                            } else {
                                fA = hVar.l;
                            }
                            rVar9.f57730f = fA;
                        }
                        rVar9.l = rVar5.l;
                        rVar9.f57725a = X1.c.c(hVar.f57524f);
                        rVar9.f57734k = hVar.f57525g;
                    } else {
                        str28 = str33;
                        str29 = str34;
                        str30 = str36;
                        int i16 = hVar.f57532o;
                        if (i16 == 1) {
                            float f33 = hVar.f57485a / 100.0f;
                            rVar9.f57727c = f33;
                            rVar9.f57726b = hVar.f57526h;
                            float f34 = Float.isNaN(hVar.f57527i) ? f33 : hVar.f57527i;
                            float f35 = Float.isNaN(hVar.f57528j) ? f33 : hVar.f57528j;
                            float f36 = rVar8.f57731g - rVar5.f57731g;
                            float f37 = rVar8.f57732h - rVar5.f57732h;
                            rVar9.f57728d = rVar9.f57727c;
                            if (!Float.isNaN(hVar.f57529k)) {
                                f33 = hVar.f57529k;
                            }
                            float f38 = rVar5.f57729e;
                            float f39 = rVar5.f57731g;
                            float f40 = (f39 / 2.0f) + f38;
                            float f41 = rVar5.f57730f;
                            float f42 = rVar5.f57732h;
                            float f43 = ((rVar8.f57731g / 2.0f) + rVar8.f57729e) - f40;
                            float f44 = ((rVar8.f57732h / 2.0f) + rVar8.f57730f) - ((f42 / 2.0f) + f41);
                            float f45 = f43 * f33;
                            float f46 = f34 * f36;
                            float f47 = f46 / 2.0f;
                            rVar9.f57729e = (int) ((f38 + f45) - f47);
                            float f48 = f33 * f44;
                            float f49 = f35 * f37;
                            float f50 = f49 / 2.0f;
                            rVar9.f57730f = (int) ((f41 + f48) - f50);
                            rVar9.f57731g = (int) (f39 + f46);
                            rVar9.f57732h = (int) (f42 + f49);
                            float f51 = Float.isNaN(hVar.l) ? 0.0f : hVar.l;
                            float f52 = (-f44) * f51;
                            float f53 = f43 * f51;
                            rVar9.f57722L = 1;
                            float f54 = (int) ((rVar5.f57729e + f45) - f47);
                            float f55 = (int) ((rVar5.f57730f + f48) - f50);
                            rVar9.f57729e = f54 + f52;
                            rVar9.f57730f = f55 + f53;
                            rVar9.l = rVar9.l;
                            rVar9.f57725a = X1.c.c(hVar.f57524f);
                            rVar9.f57734k = hVar.f57525g;
                        } else if (i16 != 2) {
                            float f56 = hVar.f57485a / 100.0f;
                            rVar9.f57727c = f56;
                            rVar9.f57726b = hVar.f57526h;
                            float f57 = Float.isNaN(hVar.f57527i) ? f56 : hVar.f57527i;
                            float f58 = Float.isNaN(hVar.f57528j) ? f56 : hVar.f57528j;
                            float f59 = rVar8.f57731g;
                            float f60 = rVar5.f57731g;
                            float f61 = f59 - f60;
                            float f62 = rVar8.f57732h;
                            float f63 = rVar5.f57732h;
                            float f64 = f62 - f63;
                            rVar9.f57728d = rVar9.f57727c;
                            float f65 = rVar5.f57729e;
                            float f66 = (f60 / 2.0f) + f65;
                            float f67 = rVar5.f57730f;
                            float f68 = ((f59 / 2.0f) + rVar8.f57729e) - f66;
                            float f69 = ((f62 / 2.0f) + rVar8.f57730f) - ((f63 / 2.0f) + f67);
                            float f70 = f61 * f57;
                            float f71 = f70 / 2.0f;
                            rVar9.f57729e = (int) (((f68 * f56) + f65) - f71);
                            float f72 = f64 * f58;
                            float f73 = f72 / 2.0f;
                            rVar9.f57730f = (int) (((f69 * f56) + f67) - f73);
                            rVar9.f57731g = (int) (f60 + f70);
                            rVar9.f57732h = (int) (f63 + f72);
                            float f74 = Float.isNaN(hVar.f57529k) ? f56 : hVar.f57529k;
                            float f75 = Float.isNaN(hVar.f57531n) ? 0.0f : hVar.f57531n;
                            float f76 = f74;
                            float f77 = Float.isNaN(hVar.l) ? f56 : hVar.l;
                            float f78 = Float.isNaN(hVar.f57530m) ? 0.0f : hVar.f57530m;
                            rVar9.f57722L = 0;
                            rVar9.f57729e = (int) (((f78 * f69) + ((f76 * f68) + rVar5.f57729e)) - f71);
                            rVar9.f57730f = (int) (((f69 * f77) + ((f68 * f75) + rVar5.f57730f)) - f73);
                            rVar9.f57725a = X1.c.c(hVar.f57524f);
                            rVar9.f57734k = hVar.f57525g;
                        } else {
                            float f79 = hVar.f57485a / 100.0f;
                            rVar9.f57727c = f79;
                            rVar9.f57726b = hVar.f57526h;
                            float f80 = Float.isNaN(hVar.f57527i) ? f79 : hVar.f57527i;
                            float f81 = Float.isNaN(hVar.f57528j) ? f79 : hVar.f57528j;
                            float f82 = rVar8.f57731g;
                            float f83 = rVar5.f57731g;
                            float f84 = f82 - f83;
                            float f85 = rVar8.f57732h;
                            float f86 = rVar5.f57732h;
                            float f87 = f85 - f86;
                            rVar9.f57728d = rVar9.f57727c;
                            float f88 = rVar5.f57729e;
                            float f89 = (f83 / 2.0f) + f88;
                            float f90 = rVar5.f57730f;
                            float f91 = (f82 / 2.0f) + rVar8.f57729e;
                            float f92 = ((f85 / 2.0f) + rVar8.f57730f) - ((f86 / 2.0f) + f90);
                            float f93 = f84 * f80;
                            rVar9.f57729e = (int) ((((f91 - f89) * f79) + f88) - (f93 / 2.0f));
                            float f94 = f87 * f81;
                            rVar9.f57730f = (int) (((f92 * f79) + f90) - (f94 / 2.0f));
                            rVar9.f57731g = (int) (f83 + f93);
                            rVar9.f57732h = (int) (f86 + f94);
                            rVar9.f57722L = 2;
                            if (!Float.isNaN(hVar.f57529k)) {
                                rVar9.f57729e = (int) (hVar.f57529k * ((int) (i10 - rVar9.f57731g)));
                            }
                            if (!Float.isNaN(hVar.l)) {
                                rVar9.f57730f = (int) (hVar.l * ((int) (i11 - rVar9.f57732h)));
                            }
                            rVar9.l = rVar9.l;
                            rVar9.f57725a = X1.c.c(hVar.f57524f);
                            rVar9.f57734k = hVar.f57525g;
                        }
                    }
                    arrayList5.add((-Collections.binarySearch(arrayList5, rVar9)) - 1, rVar9);
                    int i17 = hVar.f57534e;
                    if (i17 != -1) {
                        this.f57599e = i17;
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
                    rVar5 = rVar7;
                    if (dVar instanceof f) {
                        hashSet8 = hashSet14;
                        dVar.d(hashSet8);
                        hashSet9 = hashSet13;
                    } else {
                        hashSet8 = hashSet14;
                        if (dVar instanceof j) {
                            hashSet9 = hashSet13;
                            dVar.d(hashSet9);
                        } else {
                            hashSet9 = hashSet13;
                            if (dVar instanceof k) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                ArrayList arrayList7 = arrayList6;
                                arrayList7.add((k) dVar);
                                arrayList6 = arrayList7;
                            } else {
                                map2 = map3;
                                dVar.f(map2);
                                dVar.d(hashSet11);
                            }
                        }
                    }
                    map2 = map3;
                }
                hashSet14 = hashSet8;
                rVar7 = rVar5;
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
        r rVar10 = rVar7;
        if (arrayList != null) {
            this.f57587A = (k[]) arrayList.toArray(new k[0]);
        }
        String str44 = "CUSTOM,";
        String str45 = ",";
        if (hashSet11.isEmpty()) {
            hashSet = hashSet16;
            hashSet2 = hashSet11;
            arrayList2 = arrayList5;
            rVar = rVar8;
            rVar2 = rVar10;
            hashSet3 = hashSet15;
            str3 = str39;
            str4 = str38;
            str5 = str43;
            str6 = str2;
            str7 = str41;
        } else {
            this.f57617y = new HashMap<>();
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                            rVar4 = rVar10;
                            str19 = str40;
                            str20 = str39;
                            str21 = str38;
                            str22 = str43;
                            str23 = str2;
                            str24 = str41;
                            if (next.equals(str19)) {
                                rVar3 = rVar8;
                                obj5 = obj6;
                                b14 = 2;
                            } else {
                                rVar3 = rVar8;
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
                            rVar3 = rVar8;
                            if (next.equals(str20)) {
                                rVar4 = rVar10;
                                obj5 = obj6;
                                str19 = str40;
                                b14 = 3;
                            } else {
                                rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
                                obj5 = obj6;
                                str19 = str40;
                                str20 = str39;
                                b14 = 4;
                            } else {
                                hashSet7 = hashSet11;
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                                rVar3 = rVar8;
                                rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                            rVar3 = rVar8;
                            rVar4 = rVar10;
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
                            iVar3 = new d.i();
                            break;
                        case 1:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = new d.j();
                            break;
                        case 2:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = new d.m();
                            break;
                        case 3:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = new d.n();
                            break;
                        case 4:
                            obj6 = obj5;
                            str40 = str19;
                            iVar3 = new d.o();
                            break;
                        case 5:
                            obj6 = obj5;
                            d.g gVar3 = new d.g();
                            str40 = str19;
                            gVar3.f57089f = false;
                            iVar3 = gVar3;
                            break;
                        case 6:
                            kVar = new d.k();
                            j jVar = kVar;
                            obj6 = obj5;
                            iVar3 = jVar;
                            str40 = str19;
                            break;
                        case 7:
                            kVar = new d.l();
                            j jVar2 = kVar;
                            obj6 = obj5;
                            iVar3 = jVar2;
                            str40 = str19;
                            break;
                        case 8:
                            kVar = new d.a();
                            j jVar3 = kVar;
                            obj6 = obj5;
                            iVar3 = jVar3;
                            str40 = str19;
                            break;
                        case 9:
                            kVar = new d.e();
                            j jVar4 = kVar;
                            obj6 = obj5;
                            iVar3 = jVar4;
                            str40 = str19;
                            break;
                        case 10:
                            kVar = new d.f();
                            j jVar5 = kVar;
                            obj6 = obj5;
                            iVar3 = jVar5;
                            str40 = str19;
                            break;
                        case 11:
                            kVar = new d.h();
                            j jVar6 = kVar;
                            obj6 = obj5;
                            iVar3 = jVar6;
                            str40 = str19;
                            break;
                        case 12:
                            kVar = new d.c();
                            j jVar7 = kVar;
                            obj6 = obj5;
                            iVar3 = jVar7;
                            str40 = str19;
                            break;
                        case 13:
                            kVar = new d.C0666d();
                            j jVar8 = kVar;
                            obj6 = obj5;
                            iVar3 = jVar8;
                            str40 = str19;
                            break;
                        case 14:
                            kVar = new d.a();
                            j jVar9 = kVar;
                            obj6 = obj5;
                            iVar3 = jVar9;
                            str40 = str19;
                            break;
                        case 15:
                            kVar = new d.a();
                            j jVar10 = kVar;
                            obj6 = obj5;
                            iVar3 = jVar10;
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
                    SparseArray<androidx.constraintlayout.widget.a> sparseArray = new SparseArray<>();
                    arrayList3 = arrayList5;
                    String str47 = next.split(",")[1];
                    for (d dVar2 : arrayList4) {
                        HashSet<String> hashSet17 = hashSet15;
                        Iterator<String> it4 = it3;
                        HashMap<String, androidx.constraintlayout.widget.a> map5 = dVar2.f57488d;
                        if (map5 != null && (aVar3 = map5.get(str47)) != null) {
                            sparseArray.append(dVar2.f57485a, aVar3);
                        }
                        it3 = it4;
                        hashSet15 = hashSet17;
                    }
                    hashSet6 = hashSet15;
                    it2 = it3;
                    d.b bVar2 = new d.b();
                    String str48 = next.split(",")[1];
                    bVar2.f57087f = sparseArray;
                    hashSet7 = hashSet11;
                    rVar3 = rVar8;
                    rVar4 = rVar10;
                    str20 = str39;
                    str21 = str38;
                    str22 = str43;
                    str24 = str41;
                    iVar3 = bVar2;
                    str23 = str2;
                }
                if (iVar3 != null) {
                    iVar3.f25453e = next;
                    this.f57617y.put(next, (d) iVar3);
                }
                str41 = str24;
                str39 = str20;
                str2 = str23;
                str43 = str22;
                str38 = str21;
                hashSet11 = hashSet7;
                arrayList5 = arrayList3;
                hashSet16 = hashSet5;
                rVar10 = rVar4;
                hashSet15 = hashSet6;
                rVar8 = rVar3;
                it3 = it2;
            }
            hashSet = hashSet16;
            hashSet2 = hashSet11;
            arrayList2 = arrayList5;
            rVar = rVar8;
            rVar2 = rVar10;
            hashSet3 = hashSet15;
            str3 = str39;
            str4 = str38;
            str5 = str43;
            str6 = str2;
            str7 = str41;
            if (arrayList4 != null) {
                for (d dVar3 : arrayList4) {
                    if (dVar3 instanceof e) {
                        dVar3.a(this.f57617y);
                    }
                }
            }
            lVar.a(this.f57617y, 0);
            lVar2.a(this.f57617y, 100);
            Iterator<String> it5 = this.f57617y.keySet().iterator();
            while (it5.hasNext()) {
                String next2 = it5.next();
                int iIntValue = (!map4.containsKey(next2) || (num = map4.get(next2)) == null) ? 0 : num.intValue();
                Iterator<String> it6 = it5;
                d dVar4 = this.f57617y.get(next2);
                if (dVar4 != null) {
                    dVar4.c(iIntValue);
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
            if (this.f57616x == null) {
                this.f57616x = new HashMap<>();
            }
            Iterator<String> it7 = hashSet3.iterator();
            while (it7.hasNext()) {
                String next3 = it7.next();
                if (!this.f57616x.containsKey(next3)) {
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
                                gVar2 = new e.g();
                                oVar = gVar2;
                                break;
                            case 1:
                                gVar2 = new e.h();
                                oVar = gVar2;
                                break;
                            case 2:
                                gVar2 = new e.k();
                                oVar = gVar2;
                                break;
                            case 3:
                                gVar2 = new e.l();
                                oVar = gVar2;
                                break;
                            case 4:
                                gVar2 = new e.m();
                                oVar = gVar2;
                                break;
                            case 5:
                                e.C0667e c0667e = new e.C0667e();
                                str45 = str45;
                                c0667e.f57094i = false;
                                oVar = c0667e;
                                break;
                            case 6:
                                iVar2 = new e.i();
                                str45 = str45;
                                oVar = iVar2;
                                break;
                            case 7:
                                iVar2 = new e.j();
                                str45 = str45;
                                oVar = iVar2;
                                break;
                            case 8:
                                iVar2 = new e.f();
                                str45 = str45;
                                oVar = iVar2;
                                break;
                            case 9:
                                iVar2 = new e.c();
                                str45 = str45;
                                oVar = iVar2;
                                break;
                            case 10:
                                iVar2 = new e.d();
                                str45 = str45;
                                oVar = iVar2;
                                break;
                            case 11:
                                iVar2 = new e.a();
                                str45 = str45;
                                oVar = iVar2;
                                break;
                            default:
                                str45 = str45;
                                oVar = null;
                                break;
                        }
                    } else {
                        SparseArray<androidx.constraintlayout.widget.a> sparseArray2 = new SparseArray<>();
                        it = it7;
                        String str49 = next3.split(str45)[1];
                        for (d dVar5 : arrayList4) {
                            String str50 = str44;
                            HashMap<String, Integer> map6 = map4;
                            HashMap<String, androidx.constraintlayout.widget.a> map7 = dVar5.f57488d;
                            if (map7 != null && (aVar2 = map7.get(str49)) != null) {
                                sparseArray2.append(dVar5.f57485a, aVar2);
                            }
                            str44 = str50;
                            map4 = map6;
                        }
                        map = map4;
                        str16 = str44;
                        e.b bVar3 = new e.b();
                        bVar3.f57092k = new SparseArray<>();
                        bVar3.f57090i = next3.split(str45)[1];
                        bVar3.f57091j = sparseArray2;
                        oVar = bVar3;
                        str45 = str45;
                        obj4 = obj6;
                        str17 = str42;
                        str18 = str40;
                    }
                    if (oVar != null) {
                        oVar.f25482f = next3;
                        this.f57616x.put(next3, (e) oVar);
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
                for (d dVar6 : arrayList4) {
                    if (dVar6 instanceof j) {
                        ((j) dVar6).g(this.f57616x);
                    }
                }
            }
            for (Iterator<String> it8 = this.f57616x.keySet().iterator(); it8.hasNext(); it8 = it8) {
                String next4 = it8.next();
                HashMap<String, Integer> map9 = map8;
                map8 = map9;
                this.f57616x.get(next4).c(map9.containsKey(next4) ? map9.get(next4).intValue() : 0);
            }
        }
        int size = arrayList2.size();
        int i18 = size + 2;
        r[] rVarArr2 = new r[i18];
        rVarArr2[0] = rVar2;
        rVarArr2[size + 1] = rVar;
        if (arrayList2.size() > 0) {
            rVarArr = rVarArr2;
            obj2 = obj;
            if (this.f57599e == -1) {
                this.f57599e = 0;
            }
        } else {
            obj2 = obj;
            rVarArr = rVarArr2;
        }
        Iterator<r> it9 = arrayList2.iterator();
        int i19 = 1;
        while (it9.hasNext()) {
            rVarArr[i19] = it9.next();
            i19++;
        }
        HashSet hashSet18 = new HashSet();
        Iterator<String> it10 = rVar.f57721H.keySet().iterator();
        while (it10.hasNext()) {
            String next5 = it10.next();
            String str51 = str9;
            Iterator<String> it11 = it10;
            r rVar11 = rVar2;
            if (rVar11.f57721H.containsKey(next5)) {
                rVar2 = rVar11;
                hashSet4 = hashSet2;
                if (!hashSet4.contains(str8 + next5)) {
                    hashSet18.add(next5);
                }
            } else {
                rVar2 = rVar11;
                hashSet4 = hashSet2;
            }
            hashSet2 = hashSet4;
            str9 = str51;
            it10 = it11;
        }
        String str52 = str9;
        String[] strArr = (String[]) hashSet18.toArray(new String[0]);
        this.f57611r = strArr;
        this.f57612s = new int[strArr.length];
        int i20 = 0;
        while (true) {
            String[] strArr2 = this.f57611r;
            if (i20 < strArr2.length) {
                String str53 = strArr2[i20];
                this.f57612s[i20] = 0;
                for (int i21 = 0; i21 < i18; i21++) {
                    if (rVarArr[i21].f57721H.containsKey(str53) && (aVar = rVarArr[i21].f57721H.get(str53)) != null) {
                        int[] iArr = this.f57612s;
                        iArr[i20] = aVar.c() + iArr[i20];
                        i20++;
                    }
                }
                i20++;
            } else {
                boolean z10 = rVarArr[0].f57734k != -1;
                int length = 18 + strArr2.length;
                boolean[] zArr = new boolean[length];
                int i22 = 1;
                while (i22 < i18) {
                    boolean z11 = z10;
                    r rVar12 = rVarArr[i22];
                    boolean[] zArr2 = zArr;
                    r rVar13 = rVarArr[i22 - 1];
                    int i23 = i22;
                    String str54 = str10;
                    boolean zE = r.e(rVar12.f57729e, rVar13.f57729e);
                    boolean zE2 = r.e(rVar12.f57730f, rVar13.f57730f);
                    zArr2[0] = zArr2[0] | r.e(rVar12.f57728d, rVar13.f57728d);
                    boolean z12 = zE | zE2 | z11;
                    zArr2[1] = zArr2[1] | z12;
                    zArr2[2] = zArr2[2] | z12;
                    zArr2[3] = zArr2[3] | r.e(rVar12.f57731g, rVar13.f57731g);
                    zArr2[4] = zArr2[4] | r.e(rVar12.f57732h, rVar13.f57732h);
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
                this.f57608o = new int[i24];
                int iMax = Math.max(2, i24);
                this.f57609p = new double[iMax];
                this.f57610q = new double[iMax];
                int i26 = 0;
                for (int i27 = 1; i27 < length; i27++) {
                    if (zArr3[i27]) {
                        this.f57608o[i26] = i27;
                        i26++;
                    }
                }
                int[] iArr2 = {i18, this.f57608o.length};
                Class cls = Double.TYPE;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
                double[] dArr2 = new double[i18];
                int i28 = 0;
                while (i28 < i18) {
                    r rVar14 = rVarArr[i28];
                    double[] dArr3 = dArr[i28];
                    int i29 = i28;
                    int[] iArr3 = this.f57608o;
                    String str56 = str3;
                    float[] fArr = {rVar14.f57728d, rVar14.f57729e, rVar14.f57730f, rVar14.f57731g, rVar14.f57732h, rVar14.f57733j};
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
                    dArr2[i29] = rVarArr[i29].f57727c;
                    i28 = i29 + 1;
                    str3 = str56;
                    str4 = str4;
                }
                String str57 = str3;
                String str58 = str4;
                int i34 = 0;
                while (true) {
                    int[] iArr4 = this.f57608o;
                    if (i34 < iArr4.length) {
                        if (iArr4[i34] < 6) {
                            String strA = B.a(new StringBuilder(), r.f57720T[this.f57608o[i34]], " [");
                            int i35 = 0;
                            while (i35 < i18) {
                                StringBuilder sbC = f.c(strA);
                                int i36 = i34;
                                sbC.append(dArr[i35][i36]);
                                strA = sbC.toString();
                                i35++;
                                i34 = i36;
                                str6 = str6;
                            }
                        }
                        i34++;
                        str6 = str6;
                    } else {
                        String str59 = str6;
                        this.f57604j = new b[this.f57611r.length + 1];
                        int i37 = 0;
                        while (true) {
                            String[] strArr3 = this.f57611r;
                            if (i37 >= strArr3.length) {
                                String str60 = str7;
                                this.f57604j[0] = b.a(this.f57599e, dArr2, dArr);
                                if (rVarArr[0].f57734k != -1) {
                                    int[] iArr5 = new int[i18];
                                    double[] dArr4 = new double[i18];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i18, 2);
                                    int i38 = 0;
                                    while (i38 < i18) {
                                        r rVar15 = rVarArr[i38];
                                        iArr5[i38] = rVar15.f57734k;
                                        dArr4[i38] = rVar15.f57727c;
                                        double[] dArr6 = dArr5[i38];
                                        dArr6[0] = rVar15.f57729e;
                                        dArr6[1] = rVar15.f57730f;
                                        i38++;
                                        i18 = i18;
                                    }
                                    this.f57605k = new a(iArr5, dArr4, dArr5);
                                }
                                this.f57618z = new HashMap<>();
                                if (arrayList4 != null) {
                                    Iterator<String> it12 = hashSet.iterator();
                                    float fC = Float.NaN;
                                    while (it12.hasNext()) {
                                        String next6 = it12.next();
                                        if (next6.startsWith("CUSTOM")) {
                                            bVar = new c.b();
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
                                                    gVar = new c.g();
                                                    break;
                                                case 1:
                                                    it12 = it12;
                                                    str60 = str15;
                                                    gVar = new c.h();
                                                    break;
                                                case 2:
                                                    it12 = it12;
                                                    str60 = str15;
                                                    gVar = new c.k();
                                                    break;
                                                case 3:
                                                    it12 = it12;
                                                    str60 = str15;
                                                    gVar = new c.l();
                                                    break;
                                                case 4:
                                                    it12 = it12;
                                                    str60 = str15;
                                                    gVar = new c.m();
                                                    break;
                                                case 5:
                                                    it12 = it12;
                                                    c.e eVar = new c.e();
                                                    str60 = str15;
                                                    eVar.f57086g = false;
                                                    gVar = eVar;
                                                    break;
                                                case 6:
                                                    iVar = new c.i();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 7:
                                                    iVar = new c.j();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 8:
                                                    iVar = new c.a();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 9:
                                                    iVar = new c.f();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 10:
                                                    iVar = new c.C0665c();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 11:
                                                    iVar = new c.d();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 12:
                                                    iVar = new c.a();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                case 13:
                                                    iVar = new c.a();
                                                    str60 = str15;
                                                    bVar = iVar;
                                                    break;
                                                default:
                                                    str60 = str15;
                                                    bVar = null;
                                                    break;
                                            }
                                            if (gVar != null) {
                                                if (gVar.f25420e == 1 && Float.isNaN(fC)) {
                                                    fC = c();
                                                }
                                                gVar.f25417b = next6;
                                                this.f57618z.put(next6, gVar);
                                            }
                                            str57 = str13;
                                            str55 = str12;
                                            str58 = str14;
                                            str52 = str11;
                                            obj2 = obj3;
                                        }
                                        gVar = bVar;
                                        if (gVar != null) {
                                            if (gVar.f25420e == 1) {
                                                fC = c();
                                            }
                                            gVar.f25417b = next6;
                                            this.f57618z.put(next6, gVar);
                                        }
                                        str57 = str13;
                                        str55 = str12;
                                        str58 = str14;
                                        str52 = str11;
                                        obj2 = obj3;
                                    }
                                    for (d dVar7 : arrayList4) {
                                        if (dVar7 instanceof f) {
                                            ((f) dVar7).g(this.f57618z);
                                        }
                                    }
                                    Iterator<c> it13 = this.f57618z.values().iterator();
                                    while (it13.hasNext()) {
                                        it13.next().c();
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
                                if (rVarArr[i42].f57721H.containsKey(str61)) {
                                    if (dArr7 == null) {
                                        dArr8 = new double[i18];
                                        androidx.constraintlayout.widget.a aVar4 = rVarArr[i42].f57721H.get(str61);
                                        dArr7 = (double[][]) Array.newInstance((Class<?>) cls, i18, aVar4 == null ? 0 : aVar4.c());
                                    }
                                    r rVar16 = rVarArr[i42];
                                    double[][] dArr9 = dArr7;
                                    dArr8[i41] = rVar16.f57727c;
                                    double[] dArr10 = dArr9[i41];
                                    androidx.constraintlayout.widget.a aVar5 = rVar16.f57721H.get(str61);
                                    if (aVar5 != null) {
                                        if (aVar5.c() == 1) {
                                            dArr10[0] = aVar5.a();
                                        } else {
                                            int iC = aVar5.c();
                                            float[] fArr2 = new float[iC];
                                            aVar5.b(fArr2);
                                            int i43 = 0;
                                            int i44 = 0;
                                            while (i43 < iC) {
                                                dArr10[i44] = fArr2[i43];
                                                i43++;
                                                i44++;
                                                iC = iC;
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
                            this.f57604j[i45] = b.a(this.f57599e, Arrays.copyOf(dArr8, i41), (double[][]) Arrays.copyOf(dArr7, i41));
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
        r rVar = this.f57600f;
        sb2.append(rVar.f57729e);
        sb2.append(" y: ");
        sb2.append(rVar.f57730f);
        sb2.append(" end: x: ");
        r rVar2 = this.f57601g;
        sb2.append(rVar2.f57729e);
        sb2.append(" y: ");
        sb2.append(rVar2.f57730f);
        return sb2.toString();
    }
}
