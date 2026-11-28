package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import p462W4.C7412e;
import p462W4.C7413f;
import p462W4.C7414g;
import p462W4.C7415h;
import p462W4.C7416i;

/* JADX INFO: renamed from: androidx.preference.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9370b extends ComponentCallbacksC9028o implements DialogPreference.InterfaceC9349a {

    /* JADX INFO: renamed from: b */
    public C7413f f33499b;

    /* JADX INFO: renamed from: c */
    public RecyclerView f33500c;

    /* JADX INFO: renamed from: d */
    public boolean f33501d;

    /* JADX INFO: renamed from: e */
    public boolean f33502e;

    /* JADX INFO: renamed from: a */
    public final c f33498a = new c();

    /* JADX INFO: renamed from: f */
    public int f33503f = R.layout.preference_list_fragment;

    /* JADX INFO: renamed from: g */
    public final a f33504g = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: h */
    public final b f33505h = new b();

    /* JADX INFO: renamed from: androidx.preference.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            AbstractC9370b abstractC9370b = AbstractC9370b.this;
            PreferenceScreen preferenceScreen = abstractC9370b.f33499b.f25094g;
            if (preferenceScreen != null) {
                abstractC9370b.f33500c.setAdapter(new C9371c(preferenceScreen));
                preferenceScreen.mo13247t();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.preference.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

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
        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = AbstractC9370b.this.f33500c;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    /* JADX INFO: renamed from: androidx.preference.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends RecyclerView.AbstractC9412m {

        /* JADX INFO: renamed from: a */
        public Drawable f33508a;

        /* JADX INFO: renamed from: b */
        public int f33509b;

        /* JADX INFO: renamed from: c */
        public boolean f33510c = true;

        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
        /* JADX INFO: renamed from: f */
        public final void mo13264f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
            if (m13266i(view, recyclerView)) {
                rect.bottom = this.f33509b;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
        /* JADX INFO: renamed from: h */
        public final void mo13265h(Canvas canvas, RecyclerView recyclerView) {
            if (this.f33508a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = recyclerView.getChildAt(i10);
                if (m13266i(childAt, recyclerView)) {
                    int height = childAt.getHeight() + ((int) childAt.getY());
                    this.f33508a.setBounds(0, height, width, this.f33509b + height);
                    this.f33508a.draw(canvas);
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public final boolean m13266i(View view, RecyclerView recyclerView) {
            RecyclerView.AbstractC9399D abstractC9399DM13453N = recyclerView.m13453N(view);
            if (!(abstractC9399DM13453N instanceof C7415h) || !((C7415h) abstractC9399DM13453N).f25106y) {
                return false;
            }
            boolean z10 = this.f33510c;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
                return z10;
            }
            RecyclerView.AbstractC9399D abstractC9399DM13453N2 = recyclerView.m13453N(recyclerView.getChildAt(iIndexOfChild + 1));
            return (abstractC9399DM13453N2 instanceof C7415h) && ((C7415h) abstractC9399DM13453N2).f25105x;
        }
    }

    /* JADX INFO: renamed from: androidx.preference.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        boolean m13267a();
    }

    /* JADX INFO: renamed from: androidx.preference.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean m13268a();
    }

    /* JADX INFO: renamed from: androidx.preference.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        /* JADX INFO: renamed from: a */
        boolean m13269a();
    }

    /* JADX INFO: renamed from: d1 */
    public final void m13263d1(int i10) {
        C7413f c7413f = this.f33499b;
        if (c7413f == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        Context contextRequireContext = requireContext();
        PreferenceScreen preferenceScreen = this.f33499b.f25094g;
        c7413f.f25092e = true;
        C7412e c7412e = new C7412e(contextRequireContext, c7413f);
        XmlResourceParser xml = contextRequireContext.getResources().getXml(i10);
        try {
            PreferenceGroup preferenceGroupM9851c = c7412e.m9851c(xml, preferenceScreen);
            xml.close();
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) preferenceGroupM9851c;
            preferenceScreen2.m13248u(c7413f);
            SharedPreferences.Editor editor = c7413f.f25091d;
            if (editor != null) {
                editor.apply();
            }
            c7413f.f25092e = false;
            C7413f c7413f2 = this.f33499b;
            PreferenceScreen preferenceScreen3 = c7413f2.f25094g;
            if (preferenceScreen2 != preferenceScreen3) {
                if (preferenceScreen3 != null) {
                    preferenceScreen3.mo13249x();
                }
                c7413f2.f25094g = preferenceScreen2;
                this.f33501d = true;
                if (this.f33502e) {
                    a aVar = this.f33504g;
                    if (aVar.hasMessages(1)) {
                        return;
                    }
                    aVar.obtainMessage(1).sendToTarget();
                }
            }
        } catch (Throwable th2) {
            xml.close();
            throw th2;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(R.attr.preferenceTheme, typedValue, true);
        int i10 = typedValue.resourceId;
        if (i10 == 0) {
            i10 = R.style.PreferenceThemeOverlay;
        }
        requireContext().getTheme().applyStyle(i10, false);
        C7413f c7413f = new C7413f(requireContext());
        this.f33499b = c7413f;
        c7413f.f25097j = this;
        if (getArguments() != null) {
            getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = requireContext().obtainStyledAttributes(null, C7416i.f25114h, R.attr.preferenceFragmentCompatStyle, 0);
        this.f33503f = typedArrayObtainStyledAttributes.getResourceId(0, this.f33503f);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(requireContext());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.f33503f, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!requireContext().getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.recycler_view)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R.layout.preference_recyclerview, viewGroup2, false);
            requireContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            recyclerView.setAccessibilityDelegateCompat(new C7414g(recyclerView));
        }
        this.f33500c = recyclerView;
        c cVar = this.f33498a;
        recyclerView.m13472g(cVar);
        if (drawable != null) {
            cVar.getClass();
            cVar.f33509b = drawable.getIntrinsicHeight();
        } else {
            cVar.f33509b = 0;
        }
        cVar.f33508a = drawable;
        AbstractC9370b abstractC9370b = AbstractC9370b.this;
        abstractC9370b.f33500c.m13457S();
        if (dimensionPixelSize != -1) {
            cVar.f33509b = dimensionPixelSize;
            abstractC9370b.f33500c.m13457S();
        }
        cVar.f33510c = z10;
        if (this.f33500c.getParent() == null) {
            viewGroup2.addView(this.f33500c);
        }
        this.f33504g.post(this.f33505h);
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        b bVar = this.f33505h;
        a aVar = this.f33504g;
        aVar.removeCallbacks(bVar);
        aVar.removeMessages(1);
        if (this.f33501d) {
            this.f33500c.setAdapter(null);
            PreferenceScreen preferenceScreen = this.f33499b.f25094g;
            if (preferenceScreen != null) {
                preferenceScreen.mo13249x();
            }
        }
        this.f33500c = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreen = this.f33499b.f25094g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.mo13243g(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        C7413f c7413f = this.f33499b;
        c7413f.f25095h = this;
        c7413f.f25096i = this;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        C7413f c7413f = this.f33499b;
        c7413f.f25095h = null;
        c7413f.f25096i = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = this.f33499b.f25094g) != null) {
            preferenceScreen2.mo13242e(bundle2);
        }
        if (this.f33501d && (preferenceScreen = this.f33499b.f25094g) != null) {
            this.f33500c.setAdapter(new C9371c(preferenceScreen));
            preferenceScreen.mo13247t();
        }
        this.f33502e = true;
    }

    @Override // androidx.preference.DialogPreference.InterfaceC9349a
    /* JADX INFO: renamed from: r0 */
    public final Preference mo13225r0(String str) {
        PreferenceScreen preferenceScreen;
        C7413f c7413f = this.f33499b;
        if (c7413f == null || (preferenceScreen = c7413f.f25094g) == null) {
            return null;
        }
        return preferenceScreen.m13252H(str);
    }
}
