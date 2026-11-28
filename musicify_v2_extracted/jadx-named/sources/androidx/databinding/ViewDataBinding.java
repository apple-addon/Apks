package androidx.databinding;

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
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9142L;
import com.apple.android.music.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import p195J3.C2454F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewDataBinding extends C8872a {

    /* JADX INFO: renamed from: M */
    public static final boolean f31007M = true;

    /* JADX INFO: renamed from: H */
    public boolean f31013H;

    /* JADX INFO: renamed from: a */
    public final RunnableC8868e f31014a;

    /* JADX INFO: renamed from: b */
    public boolean f31015b;

    /* JADX INFO: renamed from: c */
    public final C8890q[] f31016c;

    /* JADX INFO: renamed from: d */
    public final View f31017d;

    /* JADX INFO: renamed from: e */
    public C8874c<AbstractC8886m, ViewDataBinding, Void> f31018e;

    /* JADX INFO: renamed from: f */
    public boolean f31019f;

    /* JADX INFO: renamed from: g */
    public final Choreographer f31020g;

    /* JADX INFO: renamed from: h */
    public final ChoreographerFrameCallbackC8888o f31021h;

    /* JADX INFO: renamed from: j */
    public final Handler f31022j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC8877f f31023k;

    /* JADX INFO: renamed from: l */
    public ViewDataBinding f31024l;

    /* JADX INFO: renamed from: x */
    public InterfaceC9131C f31025x;

    /* JADX INFO: renamed from: y */
    public C8870g f31026y;

    /* JADX INFO: renamed from: L */
    public static final int f31006L = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: Q */
    public static final C8864a f31008Q = new C8864a();

    /* JADX INFO: renamed from: T */
    public static final C8865b f31009T = new C8865b();

    /* JADX INFO: renamed from: U */
    public static final C8866c f31010U = new C8866c();

    /* JADX INFO: renamed from: V */
    public static final ReferenceQueue<ViewDataBinding> f31011V = new ReferenceQueue<>();

    /* JADX INFO: renamed from: W */
    public static final ViewOnAttachStateChangeListenerC8867d f31012W = new ViewOnAttachStateChangeListenerC8867d();

    /* JADX INFO: compiled from: MusicApp */
    public static class LiveDataListener implements InterfaceC9141K, InterfaceC8883l<AbstractC9138H<?>> {
        WeakReference<InterfaceC9131C> mLifecycleOwnerRef = null;
        final C8890q<AbstractC9138H<?>> mListener;

        public LiveDataListener(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.mListener = new C8890q<>(viewDataBinding, i10, this, referenceQueue);
        }

        private InterfaceC9131C getLifecycleOwner() {
            WeakReference<InterfaceC9131C> weakReference = this.mLifecycleOwnerRef;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }

        public C8890q<AbstractC9138H<?>> getListener() {
            return this.mListener;
        }

        @Override // androidx.lifecycle.InterfaceC9141K
        public void onChanged(Object obj) {
            C8890q<AbstractC9138H<?>> c8890q = this.mListener;
            ViewDataBinding viewDataBinding = (ViewDataBinding) c8890q.get();
            if (viewDataBinding == null) {
                c8890q.m11720a();
            }
            if (viewDataBinding != null) {
                C8890q<AbstractC9138H<?>> c8890q2 = this.mListener;
                int i10 = c8890q2.f31055b;
                AbstractC9138H<?> abstractC9138H = c8890q2.f31056c;
                if (viewDataBinding.f31013H || !viewDataBinding.mo11682S(i10, 0, abstractC9138H)) {
                    return;
                }
                viewDataBinding.m11684b0();
            }
        }

        @Override // androidx.databinding.InterfaceC8883l
        public void setLifecycleOwner(InterfaceC9131C interfaceC9131C) {
            InterfaceC9131C lifecycleOwner = getLifecycleOwner();
            AbstractC9138H<?> abstractC9138H = this.mListener.f31056c;
            if (abstractC9138H != null) {
                if (lifecycleOwner != null) {
                    abstractC9138H.removeObserver(this);
                }
                if (interfaceC9131C != null) {
                    abstractC9138H.observe(interfaceC9131C, this);
                }
            }
            if (interfaceC9131C != null) {
                this.mLifecycleOwnerRef = new WeakReference<>(interfaceC9131C);
            }
        }

        @Override // androidx.databinding.InterfaceC8883l
        public void addListener(AbstractC9138H<?> abstractC9138H) {
            InterfaceC9131C lifecycleOwner = getLifecycleOwner();
            if (lifecycleOwner != null) {
                abstractC9138H.observe(lifecycleOwner, this);
            }
        }

        @Override // androidx.databinding.InterfaceC8883l
        public void removeListener(AbstractC9138H<?> abstractC9138H) {
            abstractC9138H.removeObserver(this);
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8864a implements InterfaceC8875d {
        @Override // androidx.databinding.InterfaceC8875d
        /* JADX INFO: renamed from: a */
        public final C8890q mo11698a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new C8871h(viewDataBinding, i10, referenceQueue).f31032a;
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C8865b implements InterfaceC8875d {
        @Override // androidx.databinding.InterfaceC8875d
        /* JADX INFO: renamed from: a */
        public final C8890q mo11698a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new LiveDataListener(viewDataBinding, i10, referenceQueue).getListener();
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C8866c extends C8874c.a<AbstractC8886m, ViewDataBinding, Void> {
        @Override // androidx.databinding.C8874c.a
        /* JADX INFO: renamed from: a */
        public final void mo11699a(Object obj, C8872a c8872a, int i10) {
            AbstractC8886m abstractC8886m = (AbstractC8886m) obj;
            ViewDataBinding viewDataBinding = (ViewDataBinding) c8872a;
            if (i10 == 1) {
                abstractC8886m.getClass();
            } else if (i10 == 2) {
                abstractC8886m.getClass();
            } else {
                if (i10 != 3) {
                    return;
                }
                abstractC8886m.mo11718a(viewDataBinding);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$e */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC8868e implements Runnable {
        public RunnableC8868e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this) {
                ViewDataBinding.this.f31015b = false;
            }
            while (true) {
                Reference<? extends ViewDataBinding> referencePoll = ViewDataBinding.f31011V.poll();
                if (referencePoll == null) {
                    break;
                } else if (referencePoll instanceof C8890q) {
                    ((C8890q) referencePoll).m11720a();
                }
            }
            if (ViewDataBinding.this.f31017d.isAttachedToWindow()) {
                ViewDataBinding.this.m11694n();
                return;
            }
            View view = ViewDataBinding.this.f31017d;
            ViewOnAttachStateChangeListenerC8867d viewOnAttachStateChangeListenerC8867d = ViewDataBinding.f31012W;
            view.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC8867d);
            ViewDataBinding.this.f31017d.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC8867d);
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8869f {

        /* JADX INFO: renamed from: a */
        public final String[][] f31028a;

        /* JADX INFO: renamed from: b */
        public final int[][] f31029b;

        /* JADX INFO: renamed from: c */
        public final int[][] f31030c;

        public C8869f(int i10) {
            this.f31028a = new String[i10][];
            this.f31029b = new int[i10][];
            this.f31030c = new int[i10][];
        }

        /* JADX INFO: renamed from: a */
        public final void m11700a(int i10, String[] strArr, int[] iArr, int[] iArr2) {
            this.f31028a[i10] = strArr;
            this.f31029b[i10] = iArr;
            this.f31030c[i10] = iArr2;
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8870g implements InterfaceC9130B {

        /* JADX INFO: renamed from: a */
        public final WeakReference<ViewDataBinding> f31031a;

        public C8870g(ViewDataBinding viewDataBinding) {
            this.f31031a = new WeakReference<>(viewDataBinding);
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f31031a.get();
            if (viewDataBinding != null) {
                viewDataBinding.m11694n();
            }
        }
    }

    public ViewDataBinding(Object obj, View view, int i10) {
        InterfaceC8877f interfaceC8877f;
        if (obj == null) {
            interfaceC8877f = null;
        } else {
            if (!(obj instanceof InterfaceC8877f)) {
                throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
            }
            interfaceC8877f = (InterfaceC8877f) obj;
        }
        this.f31014a = new RunnableC8868e();
        this.f31015b = false;
        this.f31023k = interfaceC8877f;
        this.f31016c = new C8890q[i10];
        this.f31017d = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f31007M) {
            this.f31020g = Choreographer.getInstance();
            this.f31021h = new ChoreographerFrameCallbackC8888o(this);
        } else {
            this.f31021h = null;
            this.f31022j = new Handler(Looper.myLooper());
        }
    }

    /* JADX INFO: renamed from: C */
    public static Object[] m11671C(InterfaceC8877f interfaceC8877f, View view, int i10, C8869f c8869f, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        m11681z(interfaceC8877f, view, objArr, c8869f, sparseIntArray, true);
        return objArr;
    }

    /* JADX INFO: renamed from: G */
    public static Object[] m11672G(InterfaceC8877f interfaceC8877f, View[] viewArr, int i10, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        for (View view : viewArr) {
            m11681z(interfaceC8877f, view, objArr, null, sparseIntArray, true);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: c0 */
    public static float m11673c0(Float f10) {
        if (f10 == null) {
            return 0.0f;
        }
        return f10.floatValue();
    }

    /* JADX INFO: renamed from: e0 */
    public static int m11674e0(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m11675f0(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: o */
    public static ViewDataBinding m11676o(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(R.id.dataBinding);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static int m11677p(View view, int i10) {
        return view.getContext().getColor(i10);
    }

    /* JADX INFO: renamed from: r */
    public static Object m11678r(Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        return objArr[0];
    }

    /* JADX INFO: renamed from: t */
    public static Object m11679t(int i10, List list) {
        if (list == null || i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    /* JADX INFO: renamed from: w */
    public static <T extends ViewDataBinding> T m11680w(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, Object obj) {
        InterfaceC8877f interfaceC8877f;
        if (obj == null) {
            interfaceC8877f = null;
        } else {
            if (!(obj instanceof InterfaceC8877f)) {
                throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
            }
            interfaceC8877f = (InterfaceC8877f) obj;
        }
        return (T) C8878g.m11715d(layoutInflater, i10, viewGroup, z10, interfaceC8877f);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX INFO: renamed from: z */
    public static void m11681z(InterfaceC8877f interfaceC8877f, View view, Object[] objArr, C8869f c8869f, SparseIntArray sparseIntArray, boolean z10) {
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
        C8869f c8869f2 = c8869f;
        if (m11676o(view) != null) {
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
                        if (c8869f2 == null) {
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
            if (c8869f2 == null) {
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
                        String[] strArr = c8869f2.f31028a[iCharAt];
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
                            int i24 = c8869f2.f31029b[iCharAt][i22];
                            int i25 = c8869f2.f31030c[iCharAt][i22];
                            String str3 = (String) viewGroup.getChildAt(i20).getTag();
                            String strM3865c = C2454F.m3865c(i17, 0, str3);
                            i10 = i17;
                            int length5 = strM3865c.length();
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
                                if (str4 != null && str4.startsWith(strM3865c)) {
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
                                objArr[i14] = C8878g.f31038a.getDataBinder(interfaceC8877f, childAt, i25);
                            } else {
                                int i30 = i26 - i20;
                                int i31 = i30 + 1;
                                View[] viewArr = new View[i31];
                                for (int i32 = 0; i32 < i31; i32++) {
                                    viewArr[i32] = viewGroup.getChildAt(i20 + i32);
                                }
                                objArr[i14] = C8878g.f31038a.getDataBinder(interfaceC8877f, viewArr, i25);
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
                    m11681z(interfaceC8877f, childAt, objArr, c8869f, sparseIntArray, false);
                }
                i20 = i11 + 1;
                c8869f2 = c8869f;
                i21 = i12;
                i17 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public abstract boolean mo11682S(int i10, int i11, Object obj);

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
    /* JADX INFO: renamed from: a0 */
    public final void m11683a0(int i10, Object obj, InterfaceC8875d interfaceC8875d) {
        if (obj == 0) {
            return;
        }
        C8890q[] c8890qArr = this.f31016c;
        C8890q c8890qMo11698a = c8890qArr[i10];
        if (c8890qMo11698a == null) {
            c8890qMo11698a = interfaceC8875d.mo11698a(this, i10, f31011V);
            c8890qArr[i10] = c8890qMo11698a;
            InterfaceC9131C interfaceC9131C = this.f31025x;
            if (interfaceC9131C != null) {
                c8890qMo11698a.f31054a.setLifecycleOwner(interfaceC9131C);
            }
        }
        c8890qMo11698a.m11720a();
        c8890qMo11698a.f31056c = obj;
        c8890qMo11698a.f31054a.addListener(obj);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m11684b0() {
        ViewDataBinding viewDataBinding = this.f31024l;
        if (viewDataBinding != null) {
            viewDataBinding.m11684b0();
            return;
        }
        InterfaceC9131C interfaceC9131C = this.f31025x;
        if (interfaceC9131C == null || interfaceC9131C.getLifecycle().mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f31015b) {
                        return;
                    }
                    this.f31015b = true;
                    if (f31007M) {
                        this.f31020g.postFrameCallback(this.f31021h);
                    } else {
                        this.f31022j.post(this.f31014a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void mo11685g0(InterfaceC9131C interfaceC9131C) {
        boolean z10 = interfaceC9131C instanceof ComponentCallbacksC9028o;
        InterfaceC9131C interfaceC9131C2 = this.f31025x;
        if (interfaceC9131C2 == interfaceC9131C) {
            return;
        }
        if (interfaceC9131C2 != null) {
            interfaceC9131C2.getLifecycle().mo12772d(this.f31026y);
        }
        this.f31025x = interfaceC9131C;
        if (interfaceC9131C != null) {
            if (this.f31026y == null) {
                this.f31026y = new C8870g(this);
            }
            interfaceC9131C.getLifecycle().mo12769a(this.f31026y);
        }
        for (C8890q c8890q : this.f31016c) {
            if (c8890q != null) {
                c8890q.f31054a.setLifecycleOwner(interfaceC9131C);
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m11686h0(View view) {
        view.setTag(R.id.dataBinding, this);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m11687i0(View[] viewArr) {
        for (View view : viewArr) {
            view.setTag(R.id.dataBinding, this);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public abstract boolean mo11688j0(int i10, Object obj);

    /* JADX INFO: renamed from: k */
    public final void m11689k(Class<?> cls) {
        if (this.f31023k != null) {
            return;
        }
        throw new IllegalStateException("Required DataBindingComponent is null in class " + getClass().getSimpleName() + ". A BindingAdapter in " + cls.getCanonicalName() + " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
    }

    /* JADX INFO: renamed from: k0 */
    public final void m11690k0() {
        for (C8890q c8890q : this.f31016c) {
            if (c8890q != null) {
                c8890q.m11720a();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo11691l();

    /* JADX INFO: renamed from: m */
    public final void m11692m() {
        if (this.f31019f) {
            m11684b0();
            return;
        }
        if (mo11696v()) {
            this.f31019f = true;
            C8874c<AbstractC8886m, ViewDataBinding, Void> c8874c = this.f31018e;
            if (c8874c != null) {
                c8874c.m11704c(this, 1);
            }
            mo11691l();
            C8874c<AbstractC8886m, ViewDataBinding, Void> c8874c2 = this.f31018e;
            if (c8874c2 != null) {
                c8874c2.m11704c(this, 3);
            }
            this.f31019f = false;
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m11693m0(int i10, AbstractC9138H abstractC9138H) {
        this.f31013H = true;
        try {
            C8865b c8865b = f31009T;
            if (abstractC9138H == null) {
                C8890q c8890q = this.f31016c[i10];
                if (c8890q != null) {
                    c8890q.m11720a();
                }
            } else {
                C8890q c8890q2 = this.f31016c[i10];
                if (c8890q2 == null) {
                    m11683a0(i10, abstractC9138H, c8865b);
                } else if (c8890q2.f31056c != abstractC9138H) {
                    c8890q2.m11720a();
                    m11683a0(i10, abstractC9138H, c8865b);
                }
            }
        } finally {
            this.f31013H = false;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m11694n() {
        ViewDataBinding viewDataBinding = this.f31024l;
        if (viewDataBinding == null) {
            m11692m();
        } else {
            viewDataBinding.m11694n();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m11695n0(int i10, InterfaceC8879h interfaceC8879h) {
        if (interfaceC8879h == null) {
            C8890q c8890q = this.f31016c[i10];
            if (c8890q != null) {
                c8890q.m11720a();
                return;
            }
            return;
        }
        C8890q c8890q2 = this.f31016c[i10];
        C8864a c8864a = f31008Q;
        if (c8890q2 == null) {
            m11683a0(i10, interfaceC8879h, c8864a);
        } else {
            if (c8890q2.f31056c == interfaceC8879h) {
                return;
            }
            c8890q2.m11720a();
            m11683a0(i10, interfaceC8879h, c8864a);
        }
    }

    /* JADX INFO: renamed from: v */
    public abstract boolean mo11696v();

    /* JADX INFO: renamed from: x */
    public abstract void mo11697x();

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$d */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnAttachStateChangeListenerC8867d implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        @TargetApi(19)
        public final void onViewAttachedToWindow(View view) {
            ViewDataBinding.m11676o(view).f31014a.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8871h extends InterfaceC8879h.a implements InterfaceC8883l<InterfaceC8879h> {

        /* JADX INFO: renamed from: a */
        public final C8890q<InterfaceC8879h> f31032a;

        public C8871h(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f31032a = new C8890q<>(viewDataBinding, i10, this, referenceQueue);
        }

        @Override // androidx.databinding.InterfaceC8879h.a
        /* JADX INFO: renamed from: a */
        public final void mo11701a(int i10, InterfaceC8879h interfaceC8879h) {
            C8890q<InterfaceC8879h> c8890q = this.f31032a;
            ViewDataBinding viewDataBinding = (ViewDataBinding) c8890q.get();
            if (viewDataBinding == null) {
                c8890q.m11720a();
            }
            if (viewDataBinding != null && c8890q.f31056c == interfaceC8879h && !viewDataBinding.f31013H && viewDataBinding.mo11682S(c8890q.f31055b, i10, interfaceC8879h)) {
                viewDataBinding.m11684b0();
            }
        }

        @Override // androidx.databinding.InterfaceC8883l
        public final void addListener(InterfaceC8879h interfaceC8879h) {
            interfaceC8879h.addOnPropertyChangedCallback(this);
        }

        @Override // androidx.databinding.InterfaceC8883l
        public final void removeListener(InterfaceC8879h interfaceC8879h) {
            interfaceC8879h.removeOnPropertyChangedCallback(this);
        }

        @Override // androidx.databinding.InterfaceC8883l
        public final void setLifecycleOwner(InterfaceC9131C interfaceC9131C) {
        }
    }
}
