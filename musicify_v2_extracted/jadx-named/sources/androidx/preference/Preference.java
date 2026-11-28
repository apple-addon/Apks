package androidx.preference;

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
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.C9037x;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.settings.fragment.BasePreferenceFragment;
import com.google.android.exoplayer2.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p041Bj.C0433a;
import p150H.C1787a;
import p462W4.C7413f;
import p462W4.C7415h;
import p462W4.C7416i;
import p758m2.C20567i;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* JADX INFO: renamed from: H */
    public final String f33410H;

    /* JADX INFO: renamed from: L */
    public Bundle f33411L;

    /* JADX INFO: renamed from: M */
    public final boolean f33412M;

    /* JADX INFO: renamed from: Q */
    public final boolean f33413Q;

    /* JADX INFO: renamed from: T */
    public final boolean f33414T;

    /* JADX INFO: renamed from: U */
    public final String f33415U;

    /* JADX INFO: renamed from: V */
    public final Object f33416V;

    /* JADX INFO: renamed from: W */
    public boolean f33417W;

    /* JADX INFO: renamed from: X */
    public boolean f33418X;

    /* JADX INFO: renamed from: Y */
    public final boolean f33419Y;

    /* JADX INFO: renamed from: Z */
    public final boolean f33420Z;

    /* JADX INFO: renamed from: a */
    public final Context f33421a;

    /* JADX INFO: renamed from: a0 */
    public final boolean f33422a0;

    /* JADX INFO: renamed from: b */
    public C7413f f33423b;

    /* JADX INFO: renamed from: b0 */
    public final boolean f33424b0;

    /* JADX INFO: renamed from: c */
    public long f33425c;

    /* JADX INFO: renamed from: c0 */
    public final boolean f33426c0;

    /* JADX INFO: renamed from: d */
    public boolean f33427d;

    /* JADX INFO: renamed from: d0 */
    public final boolean f33428d0;

    /* JADX INFO: renamed from: e */
    public BasePreferenceFragment f33429e;

    /* JADX INFO: renamed from: e0 */
    public final boolean f33430e0;

    /* JADX INFO: renamed from: f */
    public InterfaceC9359d f33431f;

    /* JADX INFO: renamed from: f0 */
    public final boolean f33432f0;

    /* JADX INFO: renamed from: g */
    public int f33433g;

    /* JADX INFO: renamed from: g0 */
    public int f33434g0;

    /* JADX INFO: renamed from: h */
    public CharSequence f33435h;

    /* JADX INFO: renamed from: h0 */
    public final int f33436h0;

    /* JADX INFO: renamed from: i0 */
    public C9371c f33437i0;

    /* JADX INFO: renamed from: j */
    public CharSequence f33438j;

    /* JADX INFO: renamed from: j0 */
    public ArrayList f33439j0;

    /* JADX INFO: renamed from: k */
    public int f33440k;

    /* JADX INFO: renamed from: k0 */
    public PreferenceGroup f33441k0;

    /* JADX INFO: renamed from: l */
    public Drawable f33442l;

    /* JADX INFO: renamed from: l0 */
    public boolean f33443l0;

    /* JADX INFO: renamed from: m0 */
    public ViewOnCreateContextMenuListenerC9360e f33444m0;

    /* JADX INFO: renamed from: n0 */
    public InterfaceC9361f f33445n0;

    /* JADX INFO: renamed from: o0 */
    public final ViewOnClickListenerC9356a f33446o0;

    /* JADX INFO: renamed from: x */
    public final String f33447x;

    /* JADX INFO: renamed from: y */
    public Intent f33448y;

    /* JADX INFO: renamed from: androidx.preference.Preference$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC9356a implements View.OnClickListener {
        public ViewOnClickListenerC9356a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Preference.this.mo13222C(view);
        }
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9357b extends AbsSavedState {
        public static final Parcelable.Creator<C9357b> CREATOR = new a();

        /* JADX INFO: renamed from: androidx.preference.Preference$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C9357b> {
            @Override // android.os.Parcelable.Creator
            public final C9357b createFromParcel(Parcel parcel) {
                return new C9357b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C9357b[] newArray(int i10) {
                return new C9357b[i10];
            }
        }

        public C9357b(Parcel parcel) {
            super(parcel);
        }
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9358c {
        /* JADX INFO: renamed from: E */
        void mo13250E(Preference preference, Serializable serializable);
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9359d {
        /* JADX INFO: renamed from: a */
        boolean mo13251a(Preference preference);
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class ViewOnCreateContextMenuListenerC9360e implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a */
        public final Preference f33450a;

        public ViewOnCreateContextMenuListenerC9360e(Preference preference) {
            this.f33450a = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            Preference preference = this.f33450a;
            CharSequence charSequenceMo13236p = preference.mo13236p();
            if (!preference.f33430e0 || TextUtils.isEmpty(charSequenceMo13236p)) {
                return;
            }
            contextMenu.setHeaderTitle(charSequenceMo13236p);
            contextMenu.add(0, 0, 0, R.string.copy).setOnMenuItemClickListener(this);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Preference preference = this.f33450a;
            ClipboardManager clipboardManager = (ClipboardManager) preference.f33421a.getSystemService("clipboard");
            CharSequence charSequenceMo13236p = preference.mo13236p();
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceMo13236p));
            Context context = preference.f33421a;
            Toast.makeText(context, context.getString(R.string.preference_copied, charSequenceMo13236p), 0).show();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9361f<T extends Preference> {
        /* JADX INFO: renamed from: a */
        CharSequence mo13233a(T t9);
    }

    public Preference(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f33433g = Log.LOG_LEVEL_OFF;
        this.f33412M = true;
        this.f33413Q = true;
        this.f33414T = true;
        this.f33417W = true;
        this.f33418X = true;
        this.f33419Y = true;
        this.f33420Z = true;
        this.f33422a0 = true;
        this.f33426c0 = true;
        this.f33432f0 = true;
        this.f33434g0 = R.layout.preference;
        this.f33446o0 = new ViewOnClickListenerC9356a();
        this.f33421a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25113g, i10, i11);
        this.f33440k = typedArrayObtainStyledAttributes.getResourceId(23, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        String string = typedArrayObtainStyledAttributes.getString(26);
        this.f33447x = string == null ? typedArrayObtainStyledAttributes.getString(6) : string;
        CharSequence text = typedArrayObtainStyledAttributes.getText(34);
        this.f33435h = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(33);
        this.f33438j = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.f33433g = typedArrayObtainStyledAttributes.getInt(28, typedArrayObtainStyledAttributes.getInt(8, Log.LOG_LEVEL_OFF));
        String string2 = typedArrayObtainStyledAttributes.getString(22);
        this.f33410H = string2 == null ? typedArrayObtainStyledAttributes.getString(13) : string2;
        this.f33434g0 = typedArrayObtainStyledAttributes.getResourceId(27, typedArrayObtainStyledAttributes.getResourceId(3, R.layout.preference));
        this.f33436h0 = typedArrayObtainStyledAttributes.getResourceId(35, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.f33412M = typedArrayObtainStyledAttributes.getBoolean(21, typedArrayObtainStyledAttributes.getBoolean(2, true));
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.f33413Q = z10;
        this.f33414T = typedArrayObtainStyledAttributes.getBoolean(29, typedArrayObtainStyledAttributes.getBoolean(1, true));
        String string3 = typedArrayObtainStyledAttributes.getString(19);
        this.f33415U = string3 == null ? typedArrayObtainStyledAttributes.getString(10) : string3;
        this.f33420Z = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, z10));
        this.f33422a0 = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, z10));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.f33416V = mo13231y(typedArrayObtainStyledAttributes, 18);
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.f33416V = mo13231y(typedArrayObtainStyledAttributes, 11);
        }
        this.f33432f0 = typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(12, true));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(32);
        this.f33424b0 = zHasValue;
        if (zHasValue) {
            this.f33426c0 = typedArrayObtainStyledAttributes.getBoolean(32, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        this.f33428d0 = typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(15, false));
        this.f33419Y = typedArrayObtainStyledAttributes.getBoolean(25, typedArrayObtainStyledAttributes.getBoolean(25, true));
        this.f33430e0 = typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(20, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: E */
    public static void m13238E(View view, boolean z10) {
        view.setEnabled(z10);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                m13238E(viewGroup.getChildAt(childCount), z10);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public Parcelable mo13227A() {
        this.f33443l0 = true;
        return AbsSavedState.EMPTY_STATE;
    }

    /* JADX INFO: renamed from: C */
    public void mo13222C(View view) {
        ComponentCallbacksC9028o componentCallbacksC9028o;
        if (mo13245q() && this.f33413Q) {
            mo13224w();
            InterfaceC9359d interfaceC9359d = this.f33431f;
            if (interfaceC9359d == null || !interfaceC9359d.mo13251a(this)) {
                C7413f c7413f = this.f33423b;
                if (c7413f != null && (componentCallbacksC9028o = c7413f.f25095h) != null) {
                    String str = this.f33410H;
                    boolean z10 = false;
                    if (str != null) {
                        boolean zM13268a = false;
                        for (ComponentCallbacksC9028o parentFragment = componentCallbacksC9028o; !zM13268a && parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                            if (parentFragment instanceof AbstractC9370b.e) {
                                zM13268a = ((AbstractC9370b.e) parentFragment).m13268a();
                            }
                        }
                        if (!zM13268a && (componentCallbacksC9028o.getContext() instanceof AbstractC9370b.e)) {
                            zM13268a = ((AbstractC9370b.e) componentCallbacksC9028o.getContext()).m13268a();
                        }
                        if (!zM13268a && (componentCallbacksC9028o.getActivity() instanceof AbstractC9370b.e)) {
                            zM13268a = ((AbstractC9370b.e) componentCallbacksC9028o.getActivity()).m13268a();
                        }
                        if (!zM13268a) {
                            AbstractC8989G parentFragmentManager = componentCallbacksC9028o.getParentFragmentManager();
                            if (this.f33411L == null) {
                                this.f33411L = new Bundle();
                            }
                            Bundle bundle = this.f33411L;
                            C9037x c9037xM12163K = parentFragmentManager.m12163K();
                            componentCallbacksC9028o.requireActivity().getClassLoader();
                            ComponentCallbacksC9028o componentCallbacksC9028oMo12219a = c9037xM12163K.mo12219a(str);
                            componentCallbacksC9028oMo12219a.setArguments(bundle);
                            componentCallbacksC9028oMo12219a.setTargetFragment(componentCallbacksC9028o, 0);
                            C9008a c9008a = new C9008a(parentFragmentManager);
                            c9008a.m12269e(((View) componentCallbacksC9028o.requireView().getParent()).getId(), componentCallbacksC9028oMo12219a, null);
                            c9008a.m12267c(null);
                            c9008a.m12297h(false);
                        }
                        z10 = true;
                    }
                    if (z10) {
                        return;
                    }
                }
                Intent intent = this.f33448y;
                if (intent != null) {
                    this.f33421a.startActivity(intent);
                }
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m13239D(String str) {
        if (m13240G() && !TextUtils.equals(str, m13244o(null))) {
            SharedPreferences.Editor editorM9854b = this.f33423b.m9854b();
            editorM9854b.putString(this.f33447x, str);
            if (this.f33423b.f25092e) {
                return;
            }
            editorM9854b.apply();
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean mo13229F() {
        return !mo13245q();
    }

    /* JADX INFO: renamed from: G */
    public final boolean m13240G() {
        return (this.f33423b == null || !this.f33414T || TextUtils.isEmpty(this.f33447x)) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.preference.Preference$c, com.apple.android.music.settings.fragment.BasePreferenceFragment] */
    /* JADX INFO: renamed from: a */
    public final boolean m13241a(Serializable serializable) {
        ?? r10 = this.f33429e;
        if (r10 == 0) {
            return true;
        }
        r10.mo13250E(this, serializable);
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i10 = this.f33433g;
        int i11 = preference2.f33433g;
        if (i10 != i11) {
            return i10 - i11;
        }
        CharSequence charSequence = this.f33435h;
        CharSequence charSequence2 = preference2.f33435h;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.f33435h.toString());
    }

    /* JADX INFO: renamed from: e */
    public void mo13242e(Bundle bundle) {
        Parcelable parcelable;
        if (TextUtils.isEmpty(this.f33447x) || (parcelable = bundle.getParcelable(this.f33447x)) == null) {
            return;
        }
        this.f33443l0 = false;
        mo13232z(parcelable);
        if (!this.f33443l0) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo13243g(Bundle bundle) {
        if (TextUtils.isEmpty(this.f33447x)) {
            return;
        }
        this.f33443l0 = false;
        Parcelable parcelableMo13227A = mo13227A();
        if (!this.f33443l0) {
            throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
        }
        if (parcelableMo13227A != null) {
            bundle.putParcelable(this.f33447x, parcelableMo13227A);
        }
    }

    /* JADX INFO: renamed from: n */
    public long mo9846n() {
        return this.f33425c;
    }

    /* JADX INFO: renamed from: o */
    public final String m13244o(String str) {
        return !m13240G() ? str : this.f33423b.m9855c().getString(this.f33447x, str);
    }

    /* JADX INFO: renamed from: p */
    public CharSequence mo13236p() {
        InterfaceC9361f interfaceC9361f = this.f33445n0;
        return interfaceC9361f != null ? interfaceC9361f.mo13233a(this) : this.f33438j;
    }

    /* JADX INFO: renamed from: q */
    public boolean mo13245q() {
        return this.f33412M && this.f33417W && this.f33418X;
    }

    /* JADX INFO: renamed from: r */
    public void mo13226r() {
        int iIndexOf;
        C9371c c9371c = this.f33437i0;
        if (c9371c == null || (iIndexOf = c9371c.f33514f.indexOf(this)) == -1) {
            return;
        }
        c9371c.f33741a.m13544d(iIndexOf, 1, this);
    }

    /* JADX INFO: renamed from: s */
    public void mo13246s(boolean z10) {
        ArrayList arrayList = this.f33439j0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Preference preference = (Preference) arrayList.get(i10);
            if (preference.f33417W == z10) {
                preference.f33417W = !z10;
                preference.mo13246s(preference.mo13229F());
                preference.mo13226r();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void mo13247t() {
        PreferenceScreen preferenceScreen;
        String str = this.f33415U;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7413f c7413f = this.f33423b;
        Preference preferenceM13252H = null;
        if (c7413f != null && (preferenceScreen = c7413f.f25094g) != null) {
            preferenceM13252H = preferenceScreen.m13252H(str);
        }
        if (preferenceM13252H == null) {
            StringBuilder sbM3022h = C1787a.m3022h("Dependency \"", str, "\" not found for preference \"");
            sbM3022h.append(this.f33447x);
            sbM3022h.append("\" (title: \"");
            sbM3022h.append((Object) this.f33435h);
            sbM3022h.append("\"");
            throw new IllegalStateException(sbM3022h.toString());
        }
        if (preferenceM13252H.f33439j0 == null) {
            preferenceM13252H.f33439j0 = new ArrayList();
        }
        preferenceM13252H.f33439j0.add(this);
        boolean zMo13229F = preferenceM13252H.mo13229F();
        if (this.f33417W == zMo13229F) {
            this.f33417W = !zMo13229F;
            mo13246s(mo13229F());
            mo13226r();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence charSequence = this.f33435h;
        if (!TextUtils.isEmpty(charSequence)) {
            sb2.append(charSequence);
            sb2.append(' ');
        }
        CharSequence charSequenceMo13236p = mo13236p();
        if (!TextUtils.isEmpty(charSequenceMo13236p)) {
            sb2.append(charSequenceMo13236p);
            sb2.append(' ');
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m13248u(C7413f c7413f) {
        long j10;
        this.f33423b = c7413f;
        if (!this.f33427d) {
            synchronized (c7413f) {
                j10 = c7413f.f25089b;
                c7413f.f25089b = 1 + j10;
            }
            this.f33425c = j10;
        }
        if (m13240G()) {
            C7413f c7413f2 = this.f33423b;
            if ((c7413f2 != null ? c7413f2.m9855c() : null).contains(this.f33447x)) {
                mo13228B(null);
                return;
            }
        }
        Object obj = this.f33416V;
        if (obj != null) {
            mo13228B(obj);
        }
    }

    /* JADX INFO: renamed from: v */
    public void mo9847v(C7415h c7415h) {
        Integer numValueOf;
        ViewOnClickListenerC9356a viewOnClickListenerC9356a = this.f33446o0;
        View view = c7415h.f33718a;
        view.setOnClickListener(viewOnClickListenerC9356a);
        view.setId(0);
        TextView textView = (TextView) c7415h.m9857s(android.R.id.summary);
        if (textView != null) {
            CharSequence charSequenceMo13236p = mo13236p();
            if (TextUtils.isEmpty(charSequenceMo13236p)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceMo13236p);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) c7415h.m9857s(android.R.id.title);
        boolean z10 = this.f33413Q;
        if (textView2 != null) {
            CharSequence charSequence = this.f33435h;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (this.f33424b0) {
                    textView2.setSingleLine(this.f33426c0);
                }
                if (!z10 && mo13245q() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) c7415h.m9857s(android.R.id.icon);
        boolean z11 = this.f33428d0;
        if (imageView != null) {
            int i10 = this.f33440k;
            if (i10 != 0 || this.f33442l != null) {
                if (this.f33442l == null) {
                    this.f33442l = C0433a.m810f(this.f33421a, i10);
                }
                Drawable drawable = this.f33442l;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.f33442l != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(z11 ? 4 : 8);
            }
        }
        View viewM9857s = c7415h.m9857s(R.id.icon_frame);
        if (viewM9857s == null) {
            viewM9857s = c7415h.m9857s(android.R.id.icon_frame);
        }
        if (viewM9857s != null) {
            if (this.f33442l != null) {
                viewM9857s.setVisibility(0);
            } else {
                viewM9857s.setVisibility(z11 ? 4 : 8);
            }
        }
        if (this.f33432f0) {
            m13238E(view, mo13245q());
        } else {
            m13238E(view, true);
        }
        view.setFocusable(z10);
        view.setClickable(z10);
        c7415h.f25105x = this.f33420Z;
        c7415h.f25106y = this.f33422a0;
        boolean z12 = this.f33430e0;
        if (z12 && this.f33444m0 == null) {
            this.f33444m0 = new ViewOnCreateContextMenuListenerC9360e(this);
        }
        view.setOnCreateContextMenuListener(z12 ? this.f33444m0 : null);
        view.setLongClickable(z12);
        if (!z12 || z10) {
            return;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        view.setBackground(null);
    }

    /* JADX INFO: renamed from: x */
    public void mo13249x() {
        ArrayList arrayList;
        PreferenceScreen preferenceScreen;
        String str = this.f33415U;
        if (str != null) {
            C7413f c7413f = this.f33423b;
            Preference preferenceM13252H = null;
            if (c7413f != null && (preferenceScreen = c7413f.f25094g) != null) {
                preferenceM13252H = preferenceScreen.m13252H(str);
            }
            if (preferenceM13252H == null || (arrayList = preferenceM13252H.f33439j0) == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    /* JADX INFO: renamed from: y */
    public Object mo13231y(TypedArray typedArray, int i10) {
        return null;
    }

    /* JADX INFO: renamed from: z */
    public void mo13232z(Parcelable parcelable) {
        this.f33443l0 = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    /* JADX INFO: renamed from: w */
    public void mo13224w() {
    }

    /* JADX INFO: renamed from: B */
    public void mo13228B(Object obj) {
    }

    public Preference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C20567i.m27117a(context, R.attr.preferenceStyle, android.R.attr.preferenceStyle));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
