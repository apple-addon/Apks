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
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import p295O1.C4303q;
import p656g8.C18688a;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11378b extends DialogFragment {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f41398b = 0;

    /* JADX INFO: renamed from: a */
    public DialogInterface.OnDismissListener f41399a;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f41400a;

        public a(d dVar) {
            this.f41400a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener onClickListener = this.f41400a.f41413b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            ExtensionsKt.m19317w(C11378b.this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ LinearLayout f41402a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LinearLayout.LayoutParams f41403b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LinearLayout.LayoutParams f41404c;

        public b(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams, LinearLayout.LayoutParams layoutParams2) {
            this.f41402a = linearLayout;
            this.f41403b = layoutParams;
            this.f41404c = layoutParams2;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            int i10 = 0;
            while (true) {
                LinearLayout linearLayout = this.f41402a;
                if (i10 >= linearLayout.getChildCount()) {
                    return true;
                }
                if (((CustomTextButton) linearLayout.getChildAt(i10)).getLineCount() > 1) {
                    linearLayout.setOrientation(1);
                    C11378b c11378b = C11378b.this;
                    LinearLayout.LayoutParams layoutParams = this.f41403b;
                    if (linearLayout.getOrientation() == 0) {
                        layoutParams.setMarginStart((int) c11378b.getResources().getDimension(R.dimen.smaller_margin_12));
                    } else {
                        layoutParams.setMargins(0, 0, 0, 0);
                    }
                    c11378b.m15724d1(linearLayout, this.f41404c);
                    return true;
                }
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f41406a;

        /* JADX INFO: renamed from: b */
        public String f41407b;

        /* JADX INFO: renamed from: c */
        public ArrayList<d> f41408c;

        /* JADX INFO: renamed from: e */
        public DialogInterface.OnDismissListener f41410e;

        /* JADX INFO: renamed from: d */
        public boolean f41409d = true;

        /* JADX INFO: renamed from: f */
        public e f41411f = e.HORIZONTAL;

        /* JADX INFO: renamed from: a */
        public C11378b mo15725a() {
            return C11378b.m15723e1(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public String f41412a;

        /* JADX INFO: renamed from: b */
        public final View.OnClickListener f41413b;

        /* JADX INFO: renamed from: c */
        public Integer f41414c = null;

        /* JADX INFO: renamed from: d */
        public boolean f41415d = true;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                d dVar = new d();
                dVar.f41414c = null;
                dVar.f41415d = true;
                dVar.f41412a = parcel.readString();
                if (parcel.readByte() == 1) {
                    dVar.f41414c = Integer.valueOf(parcel.readInt());
                }
                return dVar;
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(String str, View.OnClickListener onClickListener) {
            this.f41412a = str;
            this.f41413b = onClickListener;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f41412a);
            if (this.f41414c == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.f41414c.intValue());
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

    /* JADX INFO: renamed from: e1 */
    public static C11378b m15723e1(c cVar) {
        C11378b c11378b = new C11378b();
        Bundle bundle = new Bundle();
        bundle.putString("dialog_title", cVar.f41406a);
        bundle.putString("dialog_message", cVar.f41407b);
        bundle.putParcelableArrayList("dialog_buttons", cVar.f41408c);
        bundle.putInt("dialog_display_position", cVar.f41411f.ordinal());
        bundle.putBoolean("dialog_cancelable", cVar.f41409d);
        bundle.putBoolean("dialog_buttons_start_align", false);
        c11378b.setArguments(bundle);
        c11378b.setCancelable(cVar.f41409d);
        c11378b.f41399a = cVar.f41410e;
        return c11378b;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m15724d1(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        if (linearLayout.getOrientation() == 0) {
            layoutParams.setMarginStart((int) getResources().getDimension(R.dimen.smaller_margin_12));
        } else {
            layoutParams.setMargins(0, (int) getResources().getDimension(R.dimen.smaller_margin_12), 0, 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f41399a;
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
        int iM19398b = (int) C15557f1.m19398b(8.0f, getContext());
        int i10 = 0;
        while (i10 < parcelableArrayList.size()) {
            d dVar = (d) parcelableArrayList.get(i10);
            CustomTextButton customTextButton = new CustomTextButton(getActivity());
            if (dVar.f41415d) {
                customTextButton.setTextAppearance(R.style.DialogButton);
            } else {
                customTextButton.setTextAppearance(R.style.DialogButtonNoCaps);
            }
            boolean z11 = dVar.f41415d;
            String upperCase = dVar.f41412a;
            if (z11) {
                upperCase = upperCase.toUpperCase();
            }
            customTextButton.setText(upperCase);
            Integer num = dVar.f41414c;
            if (num != null) {
                customTextButton.setTextColor(num.intValue());
            }
            customTextButton.setGravity(arguments.getBoolean(str) == z10 ? 8388611 : 8388613);
            String str2 = str;
            C15566i1.m19449q(customTextButton, null, new C18688a(C4303q.m6517p(4294967296L, C15557f1.m19399c(customTextButton.getTextSize(), customTextButton.getContext())), R.font.medium, 28, 0L), false, 8);
            customTextButton.setOnClickListener(new a(dVar));
            if (i10 == 0) {
                if (linearLayout.getOrientation() == 0) {
                    layoutParams.setMarginStart((int) getResources().getDimension(R.dimen.smaller_margin_12));
                } else {
                    layoutParams.setMargins(0, 0, 0, 0);
                }
                linearLayout.addView(customTextButton, layoutParams);
            } else {
                m15724d1(linearLayout, layoutParams2);
                linearLayout.addView(customTextButton, layoutParams2);
            }
            customTextButton.setPadding(iM19398b, iM19398b, iM19398b, iM19398b);
            i10++;
            str = str2;
            z10 = true;
        }
        dialog.getWindow().getDecorView().getViewTreeObserver().addOnPreDrawListener(new b(linearLayout, layoutParams, layoutParams2));
        dialog.getWindow().getDecorView().invalidate();
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(AbstractC8989G abstractC8989G, String str) {
        abstractC8989G.getClass();
        C9008a c9008a = new C9008a(abstractC8989G);
        c9008a.mo12268d(0, this, str, 1);
        c9008a.m12297h(true);
    }
}
