package androidx.preference;

import H.C1151a;
import W4.h;
import W4.i;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.C2875x;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import com.apple.android.music.R;
import com.apple.android.music.settings.fragment.BasePreferenceFragment;
import com.google.android.exoplayer2.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final String f32910H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Bundle f32911L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f32912M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f32913Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f32914T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final String f32915U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Object f32916V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f32917W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f32918X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final boolean f32919Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final boolean f32920Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32921a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final boolean f32922a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W4.f f32923b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f32924b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f32925c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f32926c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32927d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final boolean f32928d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BasePreferenceFragment f32929e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f32930e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f32931f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f32932f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32933g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f32934g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f32935h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int f32936h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public androidx.preference.c f32937i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f32938j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ArrayList f32939j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32940k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public PreferenceGroup f32941k0;
    public Drawable l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f32942l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public e f32943m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public f f32944n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final a f32945o0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f32946x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Intent f32947y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Preference.this.C(view);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbsSavedState {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcel parcel) {
            super(parcel);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void E(Preference preference, Serializable serializable);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        boolean a(Preference preference);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Preference f32949a;

        public e(Preference preference) {
            this.f32949a = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            Preference preference = this.f32949a;
            CharSequence charSequenceP = preference.p();
            if (!preference.f32930e0 || TextUtils.isEmpty(charSequenceP)) {
                return;
            }
            contextMenu.setHeaderTitle(charSequenceP);
            contextMenu.add(0, 0, 0, R.string.copy).setOnMenuItemClickListener(this);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Preference preference = this.f32949a;
            ClipboardManager clipboardManager = (ClipboardManager) preference.f32921a.getSystemService("clipboard");
            CharSequence charSequenceP = preference.p();
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceP));
            Context context = preference.f32921a;
            Toast.makeText(context, context.getString(R.string.preference_copied, charSequenceP), 0).show();
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f<T extends Preference> {
        CharSequence a(T t9);
    }

    public Preference(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f32933g = Log.LOG_LEVEL_OFF;
        this.f32912M = true;
        this.f32913Q = true;
        this.f32914T = true;
        this.f32917W = true;
        this.f32918X = true;
        this.f32919Y = true;
        this.f32920Z = true;
        this.f32922a0 = true;
        this.f32926c0 = true;
        this.f32932f0 = true;
        this.f32934g0 = R.layout.preference;
        this.f32945o0 = new a();
        this.f32921a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f24784g, i10, i11);
        this.f32940k = typedArrayObtainStyledAttributes.getResourceId(23, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        String string = typedArrayObtainStyledAttributes.getString(26);
        this.f32946x = string == null ? typedArrayObtainStyledAttributes.getString(6) : string;
        CharSequence text = typedArrayObtainStyledAttributes.getText(34);
        this.f32935h = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(33);
        this.f32938j = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.f32933g = typedArrayObtainStyledAttributes.getInt(28, typedArrayObtainStyledAttributes.getInt(8, Log.LOG_LEVEL_OFF));
        String string2 = typedArrayObtainStyledAttributes.getString(22);
        this.f32910H = string2 == null ? typedArrayObtainStyledAttributes.getString(13) : string2;
        this.f32934g0 = typedArrayObtainStyledAttributes.getResourceId(27, typedArrayObtainStyledAttributes.getResourceId(3, R.layout.preference));
        this.f32936h0 = typedArrayObtainStyledAttributes.getResourceId(35, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.f32912M = typedArrayObtainStyledAttributes.getBoolean(21, typedArrayObtainStyledAttributes.getBoolean(2, true));
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.f32913Q = z10;
        this.f32914T = typedArrayObtainStyledAttributes.getBoolean(29, typedArrayObtainStyledAttributes.getBoolean(1, true));
        String string3 = typedArrayObtainStyledAttributes.getString(19);
        this.f32915U = string3 == null ? typedArrayObtainStyledAttributes.getString(10) : string3;
        this.f32920Z = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, z10));
        this.f32922a0 = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, z10));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.f32916V = y(typedArrayObtainStyledAttributes, 18);
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.f32916V = y(typedArrayObtainStyledAttributes, 11);
        }
        this.f32932f0 = typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(12, true));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(32);
        this.f32924b0 = zHasValue;
        if (zHasValue) {
            this.f32926c0 = typedArrayObtainStyledAttributes.getBoolean(32, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        this.f32928d0 = typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(15, false));
        this.f32919Y = typedArrayObtainStyledAttributes.getBoolean(25, typedArrayObtainStyledAttributes.getBoolean(25, true));
        this.f32930e0 = typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(20, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void E(View view, boolean z10) {
        view.setEnabled(z10);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                E(viewGroup.getChildAt(childCount), z10);
            }
        }
    }

    public Parcelable A() {
        this.f32942l0 = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public void C(View view) {
        ComponentCallbacksC2867o componentCallbacksC2867o;
        if (q() && this.f32913Q) {
            w();
            d dVar = this.f32931f;
            if (dVar == null || !dVar.a(this)) {
                W4.f fVar = this.f32923b;
                if (fVar != null && (componentCallbacksC2867o = fVar.f24767h) != null) {
                    String str = this.f32910H;
                    boolean z10 = false;
                    if (str != null) {
                        boolean zA = false;
                        for (ComponentCallbacksC2867o parentFragment = componentCallbacksC2867o; !zA && parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                            if (parentFragment instanceof androidx.preference.b.e) {
                                zA = ((androidx.preference.b.e) parentFragment).a();
                            }
                        }
                        if (!zA && (componentCallbacksC2867o.getContext() instanceof androidx.preference.b.e)) {
                            zA = ((androidx.preference.b.e) componentCallbacksC2867o.getContext()).a();
                        }
                        if (!zA && (componentCallbacksC2867o.getActivity() instanceof androidx.preference.b.e)) {
                            zA = ((androidx.preference.b.e) componentCallbacksC2867o.getActivity()).a();
                        }
                        if (!zA) {
                            G parentFragmentManager = componentCallbacksC2867o.getParentFragmentManager();
                            if (this.f32911L == null) {
                                this.f32911L = new Bundle();
                            }
                            Bundle bundle = this.f32911L;
                            C2875x c2875xK = parentFragmentManager.K();
                            componentCallbacksC2867o.requireActivity().getClassLoader();
                            ComponentCallbacksC2867o componentCallbacksC2867oA = c2875xK.a(str);
                            componentCallbacksC2867oA.setArguments(bundle);
                            componentCallbacksC2867oA.setTargetFragment(componentCallbacksC2867o, 0);
                            C2853a c2853a = new C2853a(parentFragmentManager);
                            c2853a.e(((View) componentCallbacksC2867o.requireView().getParent()).getId(), componentCallbacksC2867oA, null);
                            c2853a.c(null);
                            c2853a.h(false);
                        }
                        z10 = true;
                    }
                    if (z10) {
                        return;
                    }
                }
                Intent intent = this.f32947y;
                if (intent != null) {
                    this.f32921a.startActivity(intent);
                }
            }
        }
    }

    public final void D(String str) {
        if (G() && !TextUtils.equals(str, o(null))) {
            SharedPreferences.Editor editorB = this.f32923b.b();
            editorB.putString(this.f32946x, str);
            if (this.f32923b.f24764e) {
                return;
            }
            editorB.apply();
        }
    }

    public boolean F() {
        return !q();
    }

    public final boolean G() {
        return (this.f32923b == null || !this.f32914T || TextUtils.isEmpty(this.f32946x)) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.preference.Preference$c, com.apple.android.music.settings.fragment.BasePreferenceFragment] */
    public final boolean a(Serializable serializable) {
        ?? r10 = this.f32929e;
        if (r10 == 0) {
            return true;
        }
        r10.E(this, serializable);
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i10 = this.f32933g;
        int i11 = preference2.f32933g;
        if (i10 != i11) {
            return i10 - i11;
        }
        CharSequence charSequence = this.f32935h;
        CharSequence charSequence2 = preference2.f32935h;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.f32935h.toString());
    }

    public void e(Bundle bundle) {
        Parcelable parcelable;
        if (TextUtils.isEmpty(this.f32946x) || (parcelable = bundle.getParcelable(this.f32946x)) == null) {
            return;
        }
        this.f32942l0 = false;
        z(parcelable);
        if (!this.f32942l0) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    public void g(Bundle bundle) {
        if (TextUtils.isEmpty(this.f32946x)) {
            return;
        }
        this.f32942l0 = false;
        Parcelable parcelableA = A();
        if (!this.f32942l0) {
            throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
        }
        if (parcelableA != null) {
            bundle.putParcelable(this.f32946x, parcelableA);
        }
    }

    public long n() {
        return this.f32925c;
    }

    public final String o(String str) {
        return !G() ? str : this.f32923b.c().getString(this.f32946x, str);
    }

    public CharSequence p() {
        f fVar = this.f32944n0;
        return fVar != null ? fVar.a(this) : this.f32938j;
    }

    public boolean q() {
        return this.f32912M && this.f32917W && this.f32918X;
    }

    public void r() {
        int iIndexOf;
        androidx.preference.c cVar = this.f32937i0;
        if (cVar == null || (iIndexOf = cVar.f33013f.indexOf(this)) == -1) {
            return;
        }
        cVar.f33237a.d(iIndexOf, 1, this);
    }

    public void s(boolean z10) {
        ArrayList arrayList = this.f32939j0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Preference preference = (Preference) arrayList.get(i10);
            if (preference.f32917W == z10) {
                preference.f32917W = !z10;
                preference.s(preference.F());
                preference.r();
            }
        }
    }

    public void t() {
        PreferenceScreen preferenceScreen;
        String str = this.f32915U;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        W4.f fVar = this.f32923b;
        Preference preferenceH = null;
        if (fVar != null && (preferenceScreen = fVar.f24766g) != null) {
            preferenceH = preferenceScreen.H(str);
        }
        if (preferenceH == null) {
            StringBuilder sbH = C1151a.h("Dependency \"", str, "\" not found for preference \"");
            sbH.append(this.f32946x);
            sbH.append("\" (title: \"");
            sbH.append((Object) this.f32935h);
            sbH.append("\"");
            throw new IllegalStateException(sbH.toString());
        }
        if (preferenceH.f32939j0 == null) {
            preferenceH.f32939j0 = new ArrayList();
        }
        preferenceH.f32939j0.add(this);
        boolean zF = preferenceH.F();
        if (this.f32917W == zF) {
            this.f32917W = !zF;
            s(F());
            r();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence charSequence = this.f32935h;
        if (!TextUtils.isEmpty(charSequence)) {
            sb2.append(charSequence);
            sb2.append(' ');
        }
        CharSequence charSequenceP = p();
        if (!TextUtils.isEmpty(charSequenceP)) {
            sb2.append(charSequenceP);
            sb2.append(' ');
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public final void u(W4.f fVar) {
        long j10;
        this.f32923b = fVar;
        if (!this.f32927d) {
            synchronized (fVar) {
                j10 = fVar.f24761b;
                fVar.f24761b = 1 + j10;
            }
            this.f32925c = j10;
        }
        if (G()) {
            W4.f fVar2 = this.f32923b;
            if ((fVar2 != null ? fVar2.c() : null).contains(this.f32946x)) {
                B(null);
                return;
            }
        }
        Object obj = this.f32916V;
        if (obj != null) {
            B(obj);
        }
    }

    public void v(h hVar) {
        Integer numValueOf;
        a aVar = this.f32945o0;
        View view = hVar.f33215a;
        view.setOnClickListener(aVar);
        view.setId(0);
        TextView textView = (TextView) hVar.s(android.R.id.summary);
        if (textView != null) {
            CharSequence charSequenceP = p();
            if (TextUtils.isEmpty(charSequenceP)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceP);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) hVar.s(android.R.id.title);
        boolean z10 = this.f32913Q;
        if (textView2 != null) {
            CharSequence charSequence = this.f32935h;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (this.f32924b0) {
                    textView2.setSingleLine(this.f32926c0);
                }
                if (!z10 && q() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) hVar.s(android.R.id.icon);
        boolean z11 = this.f32928d0;
        if (imageView != null) {
            int i10 = this.f32940k;
            if (i10 != 0 || this.l != null) {
                if (this.l == null) {
                    this.l = Bj.a.f(this.f32921a, i10);
                }
                Drawable drawable = this.l;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.l != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(z11 ? 4 : 8);
            }
        }
        View viewS = hVar.s(R.id.icon_frame);
        if (viewS == null) {
            viewS = hVar.s(android.R.id.icon_frame);
        }
        if (viewS != null) {
            if (this.l != null) {
                viewS.setVisibility(0);
            } else {
                viewS.setVisibility(z11 ? 4 : 8);
            }
        }
        if (this.f32932f0) {
            E(view, q());
        } else {
            E(view, true);
        }
        view.setFocusable(z10);
        view.setClickable(z10);
        hVar.f24776x = this.f32920Z;
        hVar.f24777y = this.f32922a0;
        boolean z12 = this.f32930e0;
        if (z12 && this.f32943m0 == null) {
            this.f32943m0 = new e(this);
        }
        view.setOnCreateContextMenuListener(z12 ? this.f32943m0 : null);
        view.setLongClickable(z12);
        if (!z12 || z10) {
            return;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        view.setBackground(null);
    }

    public void x() {
        ArrayList arrayList;
        PreferenceScreen preferenceScreen;
        String str = this.f32915U;
        if (str != null) {
            W4.f fVar = this.f32923b;
            Preference preferenceH = null;
            if (fVar != null && (preferenceScreen = fVar.f24766g) != null) {
                preferenceH = preferenceScreen.H(str);
            }
            if (preferenceH == null || (arrayList = preferenceH.f32939j0) == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    public Object y(TypedArray typedArray, int i10) {
        return null;
    }

    public void z(Parcelable parcelable) {
        this.f32942l0 = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public void w() {
    }

    public void B(Object obj) {
    }

    public Preference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p253m2.i.a(context, R.attr.preferenceStyle, android.R.attr.preferenceStyle));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
