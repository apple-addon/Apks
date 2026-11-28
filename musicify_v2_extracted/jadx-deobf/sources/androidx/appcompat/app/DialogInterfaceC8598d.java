package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.view.menu.DialogInterfaceOnKeyListenerC8607g;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;
import p722k.DialogC19623r;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.appcompat.app.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceC8598d extends DialogC19623r implements DialogInterface {

    /* JADX INFO: renamed from: f */
    public final AlertController f29759f;

    /* JADX INFO: renamed from: androidx.appcompat.app.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final AlertController.C8592b f29760a;

        /* JADX INFO: renamed from: b */
        public final int f29761b;

        public a(Context context) {
            this(context, DialogInterfaceC8598d.m11191e(context, 0));
        }

        /* JADX INFO: renamed from: a */
        public final void m11192a(int i10) {
            AlertController.C8592b c8592b = this.f29760a;
            c8592b.f29736f = c8592b.f29731a.getText(i10);
        }

        /* JADX INFO: renamed from: b */
        public final void m11193b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C8592b c8592b = this.f29760a;
            c8592b.f29739i = charSequence;
            c8592b.f29740j = onClickListener;
        }

        /* JADX INFO: renamed from: c */
        public final void m11194c(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C8592b c8592b = this.f29760a;
            c8592b.f29737g = charSequence;
            c8592b.f29738h = onClickListener;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v7, types: [android.widget.ListAdapter] */
        public DialogInterfaceC8598d create() {
            ?? c8594d;
            AlertController.C8592b c8592b = this.f29760a;
            DialogInterfaceC8598d dialogInterfaceC8598d = new DialogInterfaceC8598d(c8592b.f29731a, this.f29761b);
            View view = c8592b.f29735e;
            AlertController alertController = dialogInterfaceC8598d.f29759f;
            if (view != null) {
                alertController.f29724w = view;
            } else {
                CharSequence charSequence = c8592b.f29734d;
                if (charSequence != null) {
                    alertController.f29705d = charSequence;
                    TextView textView = alertController.f29722u;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = c8592b.f29733c;
                if (drawable != null) {
                    alertController.f29720s = drawable;
                    ImageView imageView = alertController.f29721t;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.f29721t.setImageDrawable(drawable);
                    }
                }
            }
            CharSequence charSequence2 = c8592b.f29736f;
            if (charSequence2 != null) {
                alertController.f29706e = charSequence2;
                TextView textView2 = alertController.f29723v;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = c8592b.f29737g;
            if (charSequence3 != null) {
                alertController.m11190c(-1, charSequence3, c8592b.f29738h);
            }
            CharSequence charSequence4 = c8592b.f29739i;
            if (charSequence4 != null) {
                alertController.m11190c(-2, charSequence4, c8592b.f29740j);
            }
            if (c8592b.f29742l != null || c8592b.f29743m != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) c8592b.f29732b.inflate(alertController.f29695A, (ViewGroup) null);
                boolean z10 = c8592b.f29747q;
                ContextThemeWrapper contextThemeWrapper = c8592b.f29731a;
                if (z10) {
                    c8594d = new C8595a(c8592b, contextThemeWrapper, alertController.f29696B, c8592b.f29742l, recycleListView);
                } else {
                    int i10 = c8592b.f29748r ? alertController.f29697C : alertController.f29698D;
                    Object obj = c8592b.f29743m;
                    c8594d = obj;
                    if (obj == null) {
                        c8594d = new AlertController.C8594d(contextThemeWrapper, i10, R.id.text1, c8592b.f29742l);
                    }
                }
                alertController.f29725x = c8594d;
                alertController.f29726y = c8592b.f29749s;
                if (c8592b.f29744n != null) {
                    recycleListView.setOnItemClickListener(new C8596b(c8592b, alertController));
                } else if (c8592b.f29750t != null) {
                    recycleListView.setOnItemClickListener(new C8597c(c8592b, recycleListView, alertController));
                }
                if (c8592b.f29748r) {
                    recycleListView.setChoiceMode(1);
                } else if (c8592b.f29747q) {
                    recycleListView.setChoiceMode(2);
                }
                alertController.f29707f = recycleListView;
            }
            View view2 = c8592b.f29745o;
            if (view2 != null) {
                alertController.f29708g = view2;
                alertController.f29709h = false;
            }
            dialogInterfaceC8598d.setCancelable(true);
            dialogInterfaceC8598d.setCanceledOnTouchOutside(true);
            dialogInterfaceC8598d.setOnCancelListener(null);
            dialogInterfaceC8598d.setOnDismissListener(null);
            DialogInterfaceOnKeyListenerC8607g dialogInterfaceOnKeyListenerC8607g = c8592b.f29741k;
            if (dialogInterfaceOnKeyListenerC8607g != null) {
                dialogInterfaceC8598d.setOnKeyListener(dialogInterfaceOnKeyListenerC8607g);
            }
            return dialogInterfaceC8598d;
        }

        /* JADX INFO: renamed from: d */
        public final DialogInterfaceC8598d m11195d() {
            DialogInterfaceC8598d dialogInterfaceC8598dCreate = create();
            dialogInterfaceC8598dCreate.show();
            return dialogInterfaceC8598dCreate;
        }

        public Context getContext() {
            return this.f29760a.f29731a;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C8592b c8592b = this.f29760a;
            c8592b.f29739i = c8592b.f29731a.getText(i10);
            c8592b.f29740j = onClickListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C8592b c8592b = this.f29760a;
            c8592b.f29737g = c8592b.f29731a.getText(i10);
            c8592b.f29738h = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f29760a.f29734d = charSequence;
            return this;
        }

        public a setView(View view) {
            this.f29760a.f29745o = view;
            return this;
        }

        public a(Context context, int i10) {
            this.f29760a = new AlertController.C8592b(new ContextThemeWrapper(context, DialogInterfaceC8598d.m11191e(context, i10)));
            this.f29761b = i10;
        }
    }

    public DialogInterfaceC8598d(ContextThemeWrapper contextThemeWrapper, int i10) {
        super(contextThemeWrapper, m11191e(contextThemeWrapper, i10));
        this.f29759f = new AlertController(getContext(), this, getWindow());
    }

    /* JADX INFO: renamed from: e */
    public static int m11191e(Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(com.apple.android.music.R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i10;
        int i11;
        int i12;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        AlertController alertController = this.f29759f;
        alertController.f29703b.setContentView(alertController.f29727z);
        Window window = alertController.f29704c;
        View viewFindViewById2 = window.findViewById(com.apple.android.music.R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(com.apple.android.music.R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(com.apple.android.music.R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(com.apple.android.music.R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(com.apple.android.music.R.id.customPanel);
        View view = alertController.f29708g;
        if (view == null) {
            view = null;
        }
        boolean z10 = view != null;
        if (!z10 || !AlertController.m11188a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z10) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(com.apple.android.music.R.id.custom);
            i10 = 2;
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.f29709h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (alertController.f29707f != null) {
                ((LinearLayout.LayoutParams) ((LinearLayoutCompat.C8627a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            i10 = 2;
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(com.apple.android.music.R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(com.apple.android.music.R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(com.apple.android.music.R.id.buttonPanel);
        ViewGroup viewGroupM11189b = AlertController.m11189b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupM11189b2 = AlertController.m11189b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM11189b3 = AlertController.m11189b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(com.apple.android.music.R.id.scrollView);
        alertController.f29719r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.f29719r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupM11189b2.findViewById(R.id.message);
        alertController.f29723v = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f29706e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.f29719r.removeView(alertController.f29723v);
                if (alertController.f29707f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.f29719r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.f29719r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.f29707f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupM11189b2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupM11189b3.findViewById(R.id.button1);
        alertController.f29710i = button;
        AlertController.ViewOnClickListenerC8591a viewOnClickListenerC8591a = alertController.f29701G;
        button.setOnClickListener(viewOnClickListenerC8591a);
        if (TextUtils.isEmpty(alertController.f29711j)) {
            alertController.f29710i.setVisibility(8);
            i11 = 0;
        } else {
            alertController.f29710i.setText(alertController.f29711j);
            alertController.f29710i.setVisibility(0);
            i11 = 1;
        }
        Button button2 = (Button) viewGroupM11189b3.findViewById(R.id.button2);
        alertController.f29713l = button2;
        button2.setOnClickListener(viewOnClickListenerC8591a);
        if (TextUtils.isEmpty(alertController.f29714m)) {
            alertController.f29713l.setVisibility(8);
        } else {
            alertController.f29713l.setText(alertController.f29714m);
            alertController.f29713l.setVisibility(0);
            i11 |= 2;
        }
        Button button3 = (Button) viewGroupM11189b3.findViewById(R.id.button3);
        alertController.f29716o = button3;
        button3.setOnClickListener(viewOnClickListenerC8591a);
        if (TextUtils.isEmpty(alertController.f29717p)) {
            alertController.f29716o.setVisibility(8);
        } else {
            alertController.f29716o.setText(alertController.f29717p);
            alertController.f29716o.setVisibility(0);
            i11 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        alertController.f29702a.getTheme().resolveAttribute(com.apple.android.music.R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data == 0) {
            i12 = i10;
        } else if (i11 == 1) {
            Button button4 = alertController.f29710i;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParams.weight = 0.5f;
            button4.setLayoutParams(layoutParams);
            i12 = i10;
        } else {
            i12 = i10;
            if (i11 == i12) {
                Button button5 = alertController.f29713l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i11 == 4) {
                Button button6 = alertController.f29716o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i11 == 0) {
            viewGroupM11189b3.setVisibility(8);
        }
        if (alertController.f29724w != null) {
            viewGroupM11189b.addView(alertController.f29724w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(com.apple.android.music.R.id.title_template).setVisibility(8);
        } else {
            alertController.f29721t = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(alertController.f29705d) || !alertController.f29699E) {
                window.findViewById(com.apple.android.music.R.id.title_template).setVisibility(8);
                alertController.f29721t.setVisibility(8);
                viewGroupM11189b.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(com.apple.android.music.R.id.alertTitle);
                alertController.f29722u = textView2;
                textView2.setText(alertController.f29705d);
                Drawable drawable = alertController.f29720s;
                if (drawable != null) {
                    alertController.f29721t.setImageDrawable(drawable);
                } else {
                    alertController.f29722u.setPadding(alertController.f29721t.getPaddingLeft(), alertController.f29721t.getPaddingTop(), alertController.f29721t.getPaddingRight(), alertController.f29721t.getPaddingBottom());
                    alertController.f29721t.setVisibility(8);
                }
            }
        }
        boolean z11 = viewGroup.getVisibility() != 8;
        int i13 = (viewGroupM11189b == null || viewGroupM11189b.getVisibility() == 8) ? 0 : 1;
        boolean z12 = viewGroupM11189b3.getVisibility() != 8;
        if (!z12 && (viewFindViewById = viewGroupM11189b2.findViewById(com.apple.android.music.R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i13 != 0) {
            NestedScrollView nestedScrollView2 = alertController.f29719r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (alertController.f29706e == null && alertController.f29707f == null) ? null : viewGroupM11189b.findViewById(com.apple.android.music.R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupM11189b2.findViewById(com.apple.android.music.R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController.RecycleListView recycleListView = alertController.f29707f;
        if (recycleListView != null && (!z12 || i13 == 0)) {
            recycleListView.setPadding(recycleListView.getPaddingLeft(), i13 != 0 ? recycleListView.getPaddingTop() : recycleListView.f29728a, recycleListView.getPaddingRight(), z12 ? recycleListView.getPaddingBottom() : recycleListView.f29729b);
        }
        if (!z11) {
            View view2 = alertController.f29707f;
            if (view2 == null) {
                view2 = alertController.f29719r;
            }
            if (view2 != null) {
                int i14 = z12 ? i12 : 0;
                View viewFindViewById11 = window.findViewById(com.apple.android.music.R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(com.apple.android.music.R.id.scrollIndicatorDown);
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24861E.e.m30949b(view2, i13 | i14, 3);
                if (viewFindViewById11 != null) {
                    viewGroupM11189b2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupM11189b2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController.RecycleListView recycleListView2 = alertController.f29707f;
        if (recycleListView2 == null || (listAdapter = alertController.f29725x) == null) {
            return;
        }
        recycleListView2.setAdapter(listAdapter);
        int i15 = alertController.f29726y;
        if (i15 > -1) {
            recycleListView2.setItemChecked(i15, true);
            recycleListView2.setSelection(i15);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f29759f.f29719r;
        if (nestedScrollView == null || !nestedScrollView.m11650c(keyEvent)) {
            return super.onKeyDown(i10, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f29759f.f29719r;
        if (nestedScrollView == null || !nestedScrollView.m11650c(keyEvent)) {
            return super.onKeyUp(i10, keyEvent);
        }
        return true;
    }

    @Override // p722k.DialogC19623r, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f29759f;
        alertController.f29705d = charSequence;
        TextView textView = alertController.f29722u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
