package com.apple.android.music.commerce.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3368b extends DialogFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f40215b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DialogInterface.OnDismissListener f40216a;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f40217a;

        public a(d dVar) {
            this.f40217a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener onClickListener = this.f40217a.f40230b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            ExtensionsKt.w(C3368b.this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewTreeObserverOnPreDrawListenerC0485b implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LinearLayout f40219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LinearLayout.LayoutParams f40220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LinearLayout.LayoutParams f40221c;

        public ViewTreeObserverOnPreDrawListenerC0485b(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams, LinearLayout.LayoutParams layoutParams2) {
            this.f40219a = linearLayout;
            this.f40220b = layoutParams;
            this.f40221c = layoutParams2;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            int i10 = 0;
            while (true) {
                LinearLayout linearLayout = this.f40219a;
                if (i10 >= linearLayout.getChildCount()) {
                    return true;
                }
                if (((CustomTextButton) linearLayout.getChildAt(i10)).getLineCount() > 1) {
                    linearLayout.setOrientation(1);
                    C3368b c3368b = C3368b.this;
                    LinearLayout.LayoutParams layoutParams = this.f40220b;
                    if (linearLayout.getOrientation() == 0) {
                        layoutParams.setMarginStart((int) c3368b.getResources().getDimension(R.dimen.smaller_margin_12));
                    } else {
                        layoutParams.setMargins(0, 0, 0, 0);
                    }
                    c3368b.d1(linearLayout, this.f40221c);
                    return true;
                }
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f40223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f40224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<d> f40225c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public DialogInterface.OnDismissListener f40227e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40226d = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public e f40228f = e.HORIZONTAL;

        public C3368b a() {
            return C3368b.e1(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f40229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View.OnClickListener f40230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f40231c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40232d = true;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                d dVar = new d();
                dVar.f40231c = null;
                dVar.f40232d = true;
                dVar.f40229a = parcel.readString();
                if (parcel.readByte() == 1) {
                    dVar.f40231c = Integer.valueOf(parcel.readInt());
                }
                return dVar;
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(String str, View.OnClickListener onClickListener) {
            this.f40229a = str;
            this.f40230b = onClickListener;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f40229a);
            if (this.f40231c == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.f40231c.intValue());
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
        private static final /* synthetic */ e[] $VALUES;
        public static final e HORIZONTAL;
        public static final e VERTICAL;

        static {
            e eVar = new e("HORIZONTAL", 0);
            HORIZONTAL = eVar;
            e eVar2 = new e("VERTICAL", 1);
            VERTICAL = eVar2;
            $VALUES = new e[]{eVar, eVar2};
        }

        public e() {
            throw null;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    public static C3368b e1(c cVar) {
        C3368b c3368b = new C3368b();
        Bundle bundle = new Bundle();
        bundle.putString("dialog_title", cVar.f40223a);
        bundle.putString("dialog_message", cVar.f40224b);
        bundle.putParcelableArrayList("dialog_buttons", cVar.f40225c);
        bundle.putInt("dialog_display_position", cVar.f40228f.ordinal());
        bundle.putBoolean("dialog_cancelable", cVar.f40226d);
        bundle.putBoolean("dialog_buttons_start_align", false);
        c3368b.setArguments(bundle);
        c3368b.setCancelable(cVar.f40226d);
        c3368b.f40216a = cVar.f40227e;
        return c3368b;
    }

    public final void d1(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        if (linearLayout.getOrientation() == 0) {
            layoutParams.setMarginStart((int) getResources().getDimension(R.dimen.smaller_margin_12));
        } else {
            layoutParams.setMargins(0, (int) getResources().getDimension(R.dimen.smaller_margin_12), 0, 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f40216a;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        Dialog dialog = new Dialog(getActivity());
        boolean z10 = true;
        dialog.getWindow().requestFeature(1);
        dialog.setContentView(R.layout.default_dialog_fragment);
        dialog.setCanceledOnTouchOutside(arguments.getBoolean("dialog_cancelable"));
        CustomTextView customTextView = (CustomTextView) dialog.findViewById(R.id.title);
        String string = arguments.getString("dialog_title");
        if (string == null || string.isEmpty()) {
            customTextView.setVisibility(8);
        } else {
            customTextView.setText(string);
        }
        CustomTextView customTextView2 = (CustomTextView) dialog.findViewById(R.id.message);
        customTextView2.setMovementMethod(new ScrollingMovementMethod());
        String string2 = arguments.getString("dialog_message");
        if (string2 == null || string2.isEmpty()) {
            customTextView2.setVisibility(8);
        } else {
            customTextView2.setText(string2);
        }
        customTextView2.setText(arguments.getString("dialog_message"));
        LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.buttons_container);
        linearLayout.setOrientation(arguments.getInt("dialog_display_position") == e.HORIZONTAL.ordinal() ? 0 : 1);
        String str = "dialog_buttons_start_align";
        linearLayout.setGravity(arguments.getBoolean("dialog_buttons_start_align") ? 8388611 : 8388613);
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("dialog_buttons");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList(1);
            parcelableArrayList.add(new d(getString(R.string.ok), null));
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        int iB = (int) f1.b(8.0f, getContext());
        int i10 = 0;
        while (i10 < parcelableArrayList.size()) {
            d dVar = (d) parcelableArrayList.get(i10);
            CustomTextButton customTextButton = new CustomTextButton(getActivity());
            if (dVar.f40232d) {
                customTextButton.setTextAppearance(R.style.DialogButton);
            } else {
                customTextButton.setTextAppearance(R.style.DialogButtonNoCaps);
            }
            boolean z11 = dVar.f40232d;
            String upperCase = dVar.f40229a;
            if (z11) {
                upperCase = upperCase.toUpperCase();
            }
            customTextButton.setText(upperCase);
            Integer num = dVar.f40231c;
            if (num != null) {
                customTextButton.setTextColor(num.intValue());
            }
            customTextButton.setGravity(arguments.getBoolean(str) == z10 ? 8388611 : 8388613);
            String str2 = str;
            i1.q(customTextButton, null, new p140g8.a(O1.q.p(4294967296L, f1.c(customTextButton.getTextSize(), customTextButton.getContext())), R.font.medium, 28, 0L), false, 8);
            customTextButton.setOnClickListener(new a(dVar));
            if (i10 == 0) {
                if (linearLayout.getOrientation() == 0) {
                    layoutParams.setMarginStart((int) getResources().getDimension(R.dimen.smaller_margin_12));
                } else {
                    layoutParams.setMargins(0, 0, 0, 0);
                }
                linearLayout.addView(customTextButton, layoutParams);
            } else {
                d1(linearLayout, layoutParams2);
                linearLayout.addView(customTextButton, layoutParams2);
            }
            customTextButton.setPadding(iB, iB, iB, iB);
            i10++;
            str = str2;
            z10 = true;
        }
        dialog.getWindow().getDecorView().getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC0485b(linearLayout, layoutParams, layoutParams2));
        dialog.getWindow().getDecorView().invalidate();
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(androidx.fragment.app.G g10, String str) {
        g10.getClass();
        C2853a c2853a = new C2853a(g10);
        c2853a.d(0, this, str, 1);
        c2853a.h(true);
    }
}
