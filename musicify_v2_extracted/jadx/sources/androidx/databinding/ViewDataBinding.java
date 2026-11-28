package androidx.databinding;

import J3.F;
import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import androidx.lifecycle.L;
import com.apple.android.music.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewDataBinding extends androidx.databinding.a {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final boolean f30554M = true;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f30560H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f30561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q[] f30563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f30564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.databinding.c<m, ViewDataBinding, Void> f30565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Choreographer f30567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f30568h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f30569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.databinding.f f30570k;
    public ViewDataBinding l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C f30571x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public g f30572y;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final int f30553L = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final a f30555Q = new a();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final b f30556T = new b();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final c f30557U = new c();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final ReferenceQueue<ViewDataBinding> f30558V = new ReferenceQueue<>();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final d f30559W = new d();

    /* JADX INFO: compiled from: MusicApp */
    public static class LiveDataListener implements K, l<H<?>> {
        WeakReference<C> mLifecycleOwnerRef = null;
        final q<H<?>> mListener;

        public LiveDataListener(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.mListener = new q<>(viewDataBinding, i10, this, referenceQueue);
        }

        private C getLifecycleOwner() {
            WeakReference<C> weakReference = this.mLifecycleOwnerRef;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }

        public q<H<?>> getListener() {
            return this.mListener;
        }

        @Override // androidx.lifecycle.K
        public void onChanged(Object obj) {
            q<H<?>> qVar = this.mListener;
            ViewDataBinding viewDataBinding = (ViewDataBinding) qVar.get();
            if (viewDataBinding == null) {
                qVar.a();
            }
            if (viewDataBinding != null) {
                q<H<?>> qVar2 = this.mListener;
                int i10 = qVar2.f30601b;
                H<?> h3 = qVar2.f30602c;
                if (viewDataBinding.f30560H || !viewDataBinding.S(i10, 0, h3)) {
                    return;
                }
                viewDataBinding.b0();
            }
        }

        @Override // androidx.databinding.l
        public void setLifecycleOwner(C c10) {
            C lifecycleOwner = getLifecycleOwner();
            H<?> h3 = this.mListener.f30602c;
            if (h3 != null) {
                if (lifecycleOwner != null) {
                    h3.removeObserver(this);
                }
                if (c10 != null) {
                    h3.observe(c10, this);
                }
            }
            if (c10 != null) {
                this.mLifecycleOwnerRef = new WeakReference<>(c10);
            }
        }

        @Override // androidx.databinding.l
        public void addListener(H<?> h3) {
            C lifecycleOwner = getLifecycleOwner();
            if (lifecycleOwner != null) {
                h3.observe(lifecycleOwner, this);
            }
        }

        @Override // androidx.databinding.l
        public void removeListener(H<?> h3) {
            h3.removeObserver(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.databinding.d {
        @Override // androidx.databinding.d
        public final q a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new h(viewDataBinding, i10, referenceQueue).f30578a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements androidx.databinding.d {
        @Override // androidx.databinding.d
        public final q a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new LiveDataListener(viewDataBinding, i10, referenceQueue).getListener();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends androidx.databinding.c.a<m, ViewDataBinding, Void> {
        @Override // androidx.databinding.c.a
        public final void a(Object obj, androidx.databinding.a aVar, int i10) {
            m mVar = (m) obj;
            ViewDataBinding viewDataBinding = (ViewDataBinding) aVar;
            if (i10 == 1) {
                mVar.getClass();
            } else if (i10 == 2) {
                mVar.getClass();
            } else {
                if (i10 != 3) {
                    return;
                }
                mVar.a(viewDataBinding);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this) {
                ViewDataBinding.this.f30562b = false;
            }
            while (true) {
                Reference<? extends ViewDataBinding> referencePoll = ViewDataBinding.f30558V.poll();
                if (referencePoll == null) {
                    break;
                } else if (referencePoll instanceof q) {
                    ((q) referencePoll).a();
                }
            }
            if (ViewDataBinding.this.f30564d.isAttachedToWindow()) {
                ViewDataBinding.this.n();
                return;
            }
            View view = ViewDataBinding.this.f30564d;
            d dVar = ViewDataBinding.f30559W;
            view.removeOnAttachStateChangeListener(dVar);
            ViewDataBinding.this.f30564d.addOnAttachStateChangeListener(dVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[][] f30574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[][] f30575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[][] f30576c;

        public f(int i10) {
            this.f30574a = new String[i10][];
            this.f30575b = new int[i10][];
            this.f30576c = new int[i10][];
        }

        public final void a(int i10, String[] strArr, int[] iArr, int[] iArr2) {
            this.f30574a[i10] = strArr;
            this.f30575b[i10] = iArr;
            this.f30576c[i10] = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g implements B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<ViewDataBinding> f30577a;

        public g(ViewDataBinding viewDataBinding) {
            this.f30577a = new WeakReference<>(viewDataBinding);
        }

        @L(AbstractC2922u.a.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f30577a.get();
            if (viewDataBinding != null) {
                viewDataBinding.n();
            }
        }
    }

    public ViewDataBinding(Object obj, View view, int i10) {
        androidx.databinding.f fVar;
        if (obj == null) {
            fVar = null;
        } else {
            if (!(obj instanceof androidx.databinding.f)) {
                throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
            }
            fVar = (androidx.databinding.f) obj;
        }
        this.f30561a = new e();
        this.f30562b = false;
        this.f30570k = fVar;
        this.f30563c = new q[i10];
        this.f30564d = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f30554M) {
            this.f30567g = Choreographer.getInstance();
            this.f30568h = new o(this);
        } else {
            this.f30568h = null;
            this.f30569j = new Handler(Looper.myLooper());
        }
    }

    public static Object[] C(androidx.databinding.f fVar, View view, int i10, f fVar2, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        z(fVar, view, objArr, fVar2, sparseIntArray, true);
        return objArr;
    }

    public static Object[] G(androidx.databinding.f fVar, View[] viewArr, int i10, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        for (View view : viewArr) {
            z(fVar, view, objArr, null, sparseIntArray, true);
        }
        return objArr;
    }

    public static float c0(Float f10) {
        if (f10 == null) {
            return 0.0f;
        }
        return f10.floatValue();
    }

    public static int e0(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean f0(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static ViewDataBinding o(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(R.id.dataBinding);
        }
        return null;
    }

    public static int p(View view, int i10) {
        return view.getContext().getColor(i10);
    }

    public static Object r(Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        return objArr[0];
    }

    public static Object t(int i10, List list) {
        if (list == null || i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    public static <T extends ViewDataBinding> T w(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, Object obj) {
        androidx.databinding.f fVar;
        if (obj == null) {
            fVar = null;
        } else {
            if (!(obj instanceof androidx.databinding.f)) {
                throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
            }
            fVar = (androidx.databinding.f) obj;
        }
        return (T) androidx.databinding.g.d(layoutInflater, i10, viewGroup, z10, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    public static void z(androidx.databinding.f fVar, View view, Object[] objArr, f fVar2, SparseIntArray sparseIntArray, boolean z10) {
        int iCharAt;
        boolean z11;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int id2;
        int i15;
        int i16;
        int length;
        f fVar3 = fVar2;
        if (o(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        int i17 = 1;
        if (z10 && str != null && str.startsWith(TtmlNode.TAG_LAYOUT)) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0 && (length = str.length()) != (i16 = iLastIndexOf + 1)) {
                int i18 = i16;
                while (true) {
                    if (i18 >= length) {
                        int length2 = str.length();
                        iCharAt = 0;
                        while (i16 < length2) {
                            iCharAt = (iCharAt * 10) + (str.charAt(i16) - '0');
                            i16++;
                        }
                        if (objArr[iCharAt] == null) {
                            objArr[iCharAt] = view;
                        }
                        if (fVar3 == null) {
                            iCharAt = -1;
                        }
                        z11 = true;
                    } else if (Character.isDigit(str.charAt(i18))) {
                        i18++;
                    }
                }
            }
            iCharAt = -1;
            z11 = false;
        } else if (str == null || !str.startsWith("binding_")) {
            iCharAt = -1;
            z11 = false;
        } else {
            int length3 = str.length();
            iCharAt = 0;
            for (int i19 = 8; i19 < length3; i19++) {
                iCharAt = (iCharAt * 10) + (str.charAt(i19) - '0');
            }
            if (objArr[iCharAt] == null) {
                objArr[iCharAt] = view;
            }
            if (fVar3 == null) {
                iCharAt = -1;
            }
            z11 = true;
        }
        if (!z11 && (id2 = view.getId()) > 0 && sparseIntArray != null && (i15 = sparseIntArray.get(id2, -1)) >= 0 && objArr[i15] == null) {
            objArr[i15] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i20 = 0;
            int i21 = 0;
            while (i20 < childCount) {
                View childAt = viewGroup.getChildAt(i20);
                if (iCharAt < 0 || !(childAt.getTag() instanceof String)) {
                    i10 = i17;
                    i11 = i20;
                    i12 = i21;
                    i13 = 0;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (str2.endsWith("_0") && str2.startsWith(TtmlNode.TAG_LAYOUT) && str2.indexOf(47) > 0) {
                        CharSequence charSequenceSubSequence = str2.subSequence(str2.indexOf(47) + i17, str2.length() - 2);
                        String[] strArr = fVar3.f30574a[iCharAt];
                        int length4 = strArr.length;
                        int i22 = i21;
                        while (true) {
                            if (i22 >= length4) {
                                i22 = -1;
                                break;
                            } else if (TextUtils.equals(charSequenceSubSequence, strArr[i22])) {
                                break;
                            } else {
                                i22++;
                            }
                        }
                        if (i22 >= 0) {
                            int i23 = i22 + 1;
                            int i24 = fVar3.f30575b[iCharAt][i22];
                            int i25 = fVar3.f30576c[iCharAt][i22];
                            String str3 = (String) viewGroup.getChildAt(i20).getTag();
                            String strC = F.c(i17, 0, str3);
                            i10 = i17;
                            int length5 = strC.length();
                            int childCount2 = viewGroup.getChildCount();
                            int i26 = i20;
                            int i27 = i20 + 1;
                            while (true) {
                                if (i27 >= childCount2) {
                                    i14 = i24;
                                    break;
                                }
                                View childAt2 = viewGroup.getChildAt(i27);
                                int i28 = i27;
                                String str4 = childAt2.getTag() instanceof String ? (String) childAt2.getTag() : null;
                                if (str4 != null && str4.startsWith(strC)) {
                                    i14 = i24;
                                    if (str4.length() == str3.length() && str4.charAt(str4.length() - 1) == '0') {
                                        break;
                                    }
                                    int length6 = str4.length();
                                    if (length6 != length5) {
                                        int i29 = length5;
                                        while (true) {
                                            if (i29 >= length6) {
                                                i26 = i28;
                                                break;
                                            } else if (!Character.isDigit(str4.charAt(i29))) {
                                                break;
                                            } else {
                                                i29++;
                                            }
                                        }
                                    }
                                } else {
                                    i14 = i24;
                                }
                                i27 = i28 + 1;
                                i24 = i14;
                            }
                            if (i26 == i20) {
                                objArr[i14] = androidx.databinding.g.f30584a.getDataBinder(fVar, childAt, i25);
                            } else {
                                int i30 = i26 - i20;
                                int i31 = i30 + 1;
                                View[] viewArr = new View[i31];
                                for (int i32 = 0; i32 < i31; i32++) {
                                    viewArr[i32] = viewGroup.getChildAt(i20 + i32);
                                }
                                objArr[i14] = androidx.databinding.g.f30584a.getDataBinder(fVar, viewArr, i25);
                                i20 += i30;
                            }
                            i12 = i23;
                            i11 = i20;
                            i13 = i10;
                        } else {
                            i10 = i17;
                            i11 = i20;
                            i12 = i21;
                            i13 = 0;
                        }
                    } else {
                        i10 = i17;
                        i11 = i20;
                        i12 = i21;
                        i13 = 0;
                    }
                }
                if (i13 == 0) {
                    z(fVar, childAt, objArr, fVar2, sparseIntArray, false);
                }
                i20 = i11 + 1;
                fVar3 = fVar2;
                i21 = i12;
                i17 = i10;
            }
        }
    }

    public abstract boolean S(int i10, int i11, Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a0(int i10, Object obj, androidx.databinding.d dVar) {
        if (obj == 0) {
            return;
        }
        q[] qVarArr = this.f30563c;
        q qVarA = qVarArr[i10];
        if (qVarA == null) {
            qVarA = dVar.a(this, i10, f30558V);
            qVarArr[i10] = qVarA;
            C c10 = this.f30571x;
            if (c10 != null) {
                qVarA.f30600a.setLifecycleOwner(c10);
            }
        }
        qVarA.a();
        qVarA.f30602c = obj;
        qVarA.f30600a.addListener(obj);
    }

    public final void b0() {
        ViewDataBinding viewDataBinding = this.l;
        if (viewDataBinding != null) {
            viewDataBinding.b0();
            return;
        }
        C c10 = this.f30571x;
        if (c10 == null || c10.getLifecycle().b().a(AbstractC2922u.b.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f30562b) {
                        return;
                    }
                    this.f30562b = true;
                    if (f30554M) {
                        this.f30567g.postFrameCallback(this.f30568h);
                    } else {
                        this.f30569j.post(this.f30561a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void g0(C c10) {
        boolean z10 = c10 instanceof ComponentCallbacksC2867o;
        C c11 = this.f30571x;
        if (c11 == c10) {
            return;
        }
        if (c11 != null) {
            c11.getLifecycle().d(this.f30572y);
        }
        this.f30571x = c10;
        if (c10 != null) {
            if (this.f30572y == null) {
                this.f30572y = new g(this);
            }
            c10.getLifecycle().a(this.f30572y);
        }
        for (q qVar : this.f30563c) {
            if (qVar != null) {
                qVar.f30600a.setLifecycleOwner(c10);
            }
        }
    }

    public final void h0(View view) {
        view.setTag(R.id.dataBinding, this);
    }

    public final void i0(View[] viewArr) {
        for (View view : viewArr) {
            view.setTag(R.id.dataBinding, this);
        }
    }

    public abstract boolean j0(int i10, Object obj);

    public final void k(Class<?> cls) {
        if (this.f30570k != null) {
            return;
        }
        throw new IllegalStateException("Required DataBindingComponent is null in class " + getClass().getSimpleName() + ". A BindingAdapter in " + cls.getCanonicalName() + " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
    }

    public final void k0() {
        for (q qVar : this.f30563c) {
            if (qVar != null) {
                qVar.a();
            }
        }
    }

    public abstract void l();

    public final void m() {
        if (this.f30566f) {
            b0();
            return;
        }
        if (v()) {
            this.f30566f = true;
            androidx.databinding.c<m, ViewDataBinding, Void> cVar = this.f30565e;
            if (cVar != null) {
                cVar.c(this, 1);
            }
            l();
            androidx.databinding.c<m, ViewDataBinding, Void> cVar2 = this.f30565e;
            if (cVar2 != null) {
                cVar2.c(this, 3);
            }
            this.f30566f = false;
        }
    }

    public final void m0(int i10, H h3) {
        this.f30560H = true;
        try {
            b bVar = f30556T;
            if (h3 == null) {
                q qVar = this.f30563c[i10];
                if (qVar != null) {
                    qVar.a();
                }
            } else {
                q qVar2 = this.f30563c[i10];
                if (qVar2 == null) {
                    a0(i10, h3, bVar);
                } else if (qVar2.f30602c != h3) {
                    qVar2.a();
                    a0(i10, h3, bVar);
                }
            }
        } finally {
            this.f30560H = false;
        }
    }

    public final void n() {
        ViewDataBinding viewDataBinding = this.l;
        if (viewDataBinding == null) {
            m();
        } else {
            viewDataBinding.n();
        }
    }

    public final void n0(int i10, androidx.databinding.h hVar) {
        if (hVar == null) {
            q qVar = this.f30563c[i10];
            if (qVar != null) {
                qVar.a();
                return;
            }
            return;
        }
        q qVar2 = this.f30563c[i10];
        a aVar = f30555Q;
        if (qVar2 == null) {
            a0(i10, hVar, aVar);
        } else {
            if (qVar2.f30602c == hVar) {
                return;
            }
            qVar2.a();
            a0(i10, hVar, aVar);
        }
    }

    public abstract boolean v();

    public abstract void x();

    /* JADX INFO: compiled from: MusicApp */
    public class d implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        @TargetApi(19)
        public final void onViewAttachedToWindow(View view) {
            ViewDataBinding.o(view).f30561a.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends androidx.databinding.h.a implements l<androidx.databinding.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<androidx.databinding.h> f30578a;

        public h(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f30578a = new q<>(viewDataBinding, i10, this, referenceQueue);
        }

        @Override // androidx.databinding.h.a
        public final void a(int i10, androidx.databinding.h hVar) {
            q<androidx.databinding.h> qVar = this.f30578a;
            ViewDataBinding viewDataBinding = (ViewDataBinding) qVar.get();
            if (viewDataBinding == null) {
                qVar.a();
            }
            if (viewDataBinding != null && qVar.f30602c == hVar && !viewDataBinding.f30560H && viewDataBinding.S(qVar.f30601b, i10, hVar)) {
                viewDataBinding.b0();
            }
        }

        @Override // androidx.databinding.l
        public final void addListener(androidx.databinding.h hVar) {
            hVar.addOnPropertyChangedCallback(this);
        }

        @Override // androidx.databinding.l
        public final void removeListener(androidx.databinding.h hVar) {
            hVar.removeOnPropertyChangedCallback(this);
        }

        @Override // androidx.databinding.l
        public final void setLifecycleOwner(C c10) {
        }
    }
}
