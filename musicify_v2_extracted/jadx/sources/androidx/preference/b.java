package androidx.preference;

import W4.g;
import W4.h;
import W4.i;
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
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends ComponentCallbacksC2867o implements DialogPreference.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W4.f f32998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f32999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33001e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f32997a = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33002f = R.layout.preference_list_fragment;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f33003g = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RunnableC0395b f33004h = new RunnableC0395b();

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
            b bVar = b.this;
            PreferenceScreen preferenceScreen = bVar.f32998b.f24766g;
            if (preferenceScreen != null) {
                bVar.f32999c.setAdapter(new androidx.preference.c(preferenceScreen));
                preferenceScreen.t();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.preference.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0395b implements Runnable {
        public RunnableC0395b() {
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
            RecyclerView recyclerView = b.this.f32999c;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends RecyclerView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f33007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33009c = true;

        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.z zVar) {
            if (i(view, recyclerView)) {
                rect.bottom = this.f33008b;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void h(Canvas canvas, RecyclerView recyclerView) {
            if (this.f33007a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = recyclerView.getChildAt(i10);
                if (i(childAt, recyclerView)) {
                    int height = childAt.getHeight() + ((int) childAt.getY());
                    this.f33007a.setBounds(0, height, width, this.f33008b + height);
                    this.f33007a.draw(canvas);
                }
            }
        }

        public final boolean i(View view, RecyclerView recyclerView) {
            RecyclerView.D dN = recyclerView.N(view);
            if (!(dN instanceof h) || !((h) dN).f24777y) {
                return false;
            }
            boolean z10 = this.f33009c;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
                return z10;
            }
            RecyclerView.D dN2 = recyclerView.N(recyclerView.getChildAt(iIndexOfChild + 1));
            return (dN2 instanceof h) && ((h) dN2).f24776x;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        boolean a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        boolean a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        boolean a();
    }

    public final void d1(int i10) {
        W4.f fVar = this.f32998b;
        if (fVar == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        Context contextRequireContext = requireContext();
        PreferenceScreen preferenceScreen = this.f32998b.f24766g;
        fVar.f24764e = true;
        W4.e eVar = new W4.e(contextRequireContext, fVar);
        XmlResourceParser xml = contextRequireContext.getResources().getXml(i10);
        try {
            PreferenceGroup preferenceGroupC = eVar.c(xml, preferenceScreen);
            xml.close();
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) preferenceGroupC;
            preferenceScreen2.u(fVar);
            SharedPreferences.Editor editor = fVar.f24763d;
            if (editor != null) {
                editor.apply();
            }
            fVar.f24764e = false;
            W4.f fVar2 = this.f32998b;
            PreferenceScreen preferenceScreen3 = fVar2.f24766g;
            if (preferenceScreen2 != preferenceScreen3) {
                if (preferenceScreen3 != null) {
                    preferenceScreen3.x();
                }
                fVar2.f24766g = preferenceScreen2;
                this.f33000d = true;
                if (this.f33001e) {
                    a aVar = this.f33003g;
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

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(R.attr.preferenceTheme, typedValue, true);
        int i10 = typedValue.resourceId;
        if (i10 == 0) {
            i10 = R.style.PreferenceThemeOverlay;
        }
        requireContext().getTheme().applyStyle(i10, false);
        W4.f fVar = new W4.f(requireContext());
        this.f32998b = fVar;
        fVar.f24769j = this;
        if (getArguments() != null) {
            getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = requireContext().obtainStyledAttributes(null, i.f24785h, R.attr.preferenceFragmentCompatStyle, 0);
        this.f33002f = typedArrayObtainStyledAttributes.getResourceId(0, this.f33002f);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(requireContext());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.f33002f, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!requireContext().getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.recycler_view)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R.layout.preference_recyclerview, viewGroup2, false);
            requireContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            recyclerView.setAccessibilityDelegateCompat(new g(recyclerView));
        }
        this.f32999c = recyclerView;
        c cVar = this.f32997a;
        recyclerView.g(cVar);
        if (drawable != null) {
            cVar.getClass();
            cVar.f33008b = drawable.getIntrinsicHeight();
        } else {
            cVar.f33008b = 0;
        }
        cVar.f33007a = drawable;
        b bVar = b.this;
        bVar.f32999c.S();
        if (dimensionPixelSize != -1) {
            cVar.f33008b = dimensionPixelSize;
            bVar.f32999c.S();
        }
        cVar.f33009c = z10;
        if (this.f32999c.getParent() == null) {
            viewGroup2.addView(this.f32999c);
        }
        this.f33003g.post(this.f33004h);
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        RunnableC0395b runnableC0395b = this.f33004h;
        a aVar = this.f33003g;
        aVar.removeCallbacks(runnableC0395b);
        aVar.removeMessages(1);
        if (this.f33000d) {
            this.f32999c.setAdapter(null);
            PreferenceScreen preferenceScreen = this.f32998b.f24766g;
            if (preferenceScreen != null) {
                preferenceScreen.x();
            }
        }
        this.f32999c = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreen = this.f32998b.f24766g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.g(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        W4.f fVar = this.f32998b;
        fVar.f24767h = this;
        fVar.f24768i = this;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        W4.f fVar = this.f32998b;
        fVar.f24767h = null;
        fVar.f24768i = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = this.f32998b.f24766g) != null) {
            preferenceScreen2.e(bundle2);
        }
        if (this.f33000d && (preferenceScreen = this.f32998b.f24766g) != null) {
            this.f32999c.setAdapter(new androidx.preference.c(preferenceScreen));
            preferenceScreen.t();
        }
        this.f33001e = true;
    }

    @Override // androidx.preference.DialogPreference.a
    public final Preference r0(String str) {
        PreferenceScreen preferenceScreen;
        W4.f fVar = this.f32998b;
        if (fVar == null || (preferenceScreen = fVar.f24766g) == null) {
            return null;
        }
        return preferenceScreen.H(str);
    }
}
