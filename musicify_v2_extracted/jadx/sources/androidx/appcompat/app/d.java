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
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;
import p212k.r;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends r implements DialogInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AlertController f29339f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AlertController.b f29340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29341b;

        public a(Context context) {
            this(context, d.e(context, 0));
        }

        public final void a(int i10) {
            AlertController.b bVar = this.f29340a;
            bVar.f29317f = bVar.f29312a.getText(i10);
        }

        public final void b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f29340a;
            bVar.f29320i = charSequence;
            bVar.f29321j = onClickListener;
        }

        public final void c(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f29340a;
            bVar.f29318g = charSequence;
            bVar.f29319h = onClickListener;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v7, types: [android.widget.ListAdapter] */
        public d create() {
            ?? dVar;
            AlertController.b bVar = this.f29340a;
            d dVar2 = new d(bVar.f29312a, this.f29341b);
            View view = bVar.f29316e;
            AlertController alertController = dVar2.f29339f;
            if (view != null) {
                alertController.w = view;
            } else {
                CharSequence charSequence = bVar.f29315d;
                if (charSequence != null) {
                    alertController.f29288d = charSequence;
                    TextView textView = alertController.f29304u;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f29314c;
                if (drawable != null) {
                    alertController.f29302s = drawable;
                    ImageView imageView = alertController.f29303t;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.f29303t.setImageDrawable(drawable);
                    }
                }
            }
            CharSequence charSequence2 = bVar.f29317f;
            if (charSequence2 != null) {
                alertController.f29289e = charSequence2;
                TextView textView2 = alertController.f29305v;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.f29318g;
            if (charSequence3 != null) {
                alertController.c(-1, charSequence3, bVar.f29319h);
            }
            CharSequence charSequence4 = bVar.f29320i;
            if (charSequence4 != null) {
                alertController.c(-2, charSequence4, bVar.f29321j);
            }
            if (bVar.l != null || bVar.f29323m != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f29313b.inflate(alertController.f29278A, (ViewGroup) null);
                boolean z10 = bVar.f29327q;
                ContextThemeWrapper contextThemeWrapper = bVar.f29312a;
                if (z10) {
                    dVar = new androidx.appcompat.app.a(bVar, contextThemeWrapper, alertController.f29279B, bVar.l, recycleListView);
                } else {
                    int i10 = bVar.f29328r ? alertController.f29280C : alertController.f29281D;
                    Object obj = bVar.f29323m;
                    dVar = obj;
                    if (obj == null) {
                        dVar = new AlertController.d(contextThemeWrapper, i10, R.id.text1, bVar.l);
                    }
                }
                alertController.f29306x = dVar;
                alertController.f29307y = bVar.f29329s;
                if (bVar.f29324n != null) {
                    recycleListView.setOnItemClickListener(new b(bVar, alertController));
                } else if (bVar.f29330t != null) {
                    recycleListView.setOnItemClickListener(new c(bVar, recycleListView, alertController));
                }
                if (bVar.f29328r) {
                    recycleListView.setChoiceMode(1);
                } else if (bVar.f29327q) {
                    recycleListView.setChoiceMode(2);
                }
                alertController.f29290f = recycleListView;
            }
            View view2 = bVar.f29325o;
            if (view2 != null) {
                alertController.f29291g = view2;
                alertController.f29292h = false;
            }
            dVar2.setCancelable(true);
            dVar2.setCanceledOnTouchOutside(true);
            dVar2.setOnCancelListener(null);
            dVar2.setOnDismissListener(null);
            g gVar = bVar.f29322k;
            if (gVar != null) {
                dVar2.setOnKeyListener(gVar);
            }
            return dVar2;
        }

        public final d d() {
            d dVarCreate = create();
            dVarCreate.show();
            return dVarCreate;
        }

        public Context getContext() {
            return this.f29340a.f29312a;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f29340a;
            bVar.f29320i = bVar.f29312a.getText(i10);
            bVar.f29321j = onClickListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f29340a;
            bVar.f29318g = bVar.f29312a.getText(i10);
            bVar.f29319h = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f29340a.f29315d = charSequence;
            return this;
        }

        public a setView(View view) {
            this.f29340a.f29325o = view;
            return this;
        }

        public a(Context context, int i10) {
            this.f29340a = new AlertController.b(new ContextThemeWrapper(context, d.e(context, i10)));
            this.f29341b = i10;
        }
    }

    public d(ContextThemeWrapper contextThemeWrapper, int i10) {
        super(contextThemeWrapper, e(contextThemeWrapper, i10));
        this.f29339f = new AlertController(getContext(), this, getWindow());
    }

    public static int e(Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(com.apple.android.music.R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i10;
        int i11;
        int i12;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        AlertController alertController = this.f29339f;
        alertController.f29286b.setContentView(alertController.f29308z);
        Window window = alertController.f29287c;
        View viewFindViewById2 = window.findViewById(com.apple.android.music.R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(com.apple.android.music.R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(com.apple.android.music.R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(com.apple.android.music.R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(com.apple.android.music.R.id.customPanel);
        View view = alertController.f29291g;
        if (view == null) {
            view = null;
        }
        boolean z10 = view != null;
        if (!z10 || !AlertController.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z10) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(com.apple.android.music.R.id.custom);
            i10 = 2;
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.f29292h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (alertController.f29290f != null) {
                ((LinearLayout.LayoutParams) ((LinearLayoutCompat.a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            i10 = 2;
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(com.apple.android.music.R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(com.apple.android.music.R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(com.apple.android.music.R.id.buttonPanel);
        ViewGroup viewGroupB = AlertController.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = AlertController.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = AlertController.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(com.apple.android.music.R.id.scrollView);
        alertController.f29301r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.f29301r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(R.id.message);
        alertController.f29305v = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f29289e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.f29301r.removeView(alertController.f29305v);
                if (alertController.f29290f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.f29301r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.f29301r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.f29290f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(R.id.button1);
        alertController.f29293i = button;
        AlertController.a aVar = alertController.f29284G;
        button.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.f29294j)) {
            alertController.f29293i.setVisibility(8);
            i11 = 0;
        } else {
            alertController.f29293i.setText(alertController.f29294j);
            alertController.f29293i.setVisibility(0);
            i11 = 1;
        }
        Button button2 = (Button) viewGroupB3.findViewById(R.id.button2);
        alertController.l = button2;
        button2.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.f29296m)) {
            alertController.l.setVisibility(8);
        } else {
            alertController.l.setText(alertController.f29296m);
            alertController.l.setVisibility(0);
            i11 |= 2;
        }
        Button button3 = (Button) viewGroupB3.findViewById(R.id.button3);
        alertController.f29298o = button3;
        button3.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.f29299p)) {
            alertController.f29298o.setVisibility(8);
        } else {
            alertController.f29298o.setText(alertController.f29299p);
            alertController.f29298o.setVisibility(0);
            i11 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        alertController.f29285a.getTheme().resolveAttribute(com.apple.android.music.R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data == 0) {
            i12 = i10;
        } else if (i11 == 1) {
            Button button4 = alertController.f29293i;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParams.weight = 0.5f;
            button4.setLayoutParams(layoutParams);
            i12 = i10;
        } else {
            i12 = i10;
            if (i11 == i12) {
                Button button5 = alertController.l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i11 == 4) {
                Button button6 = alertController.f29298o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i11 == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (alertController.w != null) {
            viewGroupB.addView(alertController.w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(com.apple.android.music.R.id.title_template).setVisibility(8);
        } else {
            alertController.f29303t = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(alertController.f29288d) || !alertController.f29282E) {
                window.findViewById(com.apple.android.music.R.id.title_template).setVisibility(8);
                alertController.f29303t.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(com.apple.android.music.R.id.alertTitle);
                alertController.f29304u = textView2;
                textView2.setText(alertController.f29288d);
                Drawable drawable = alertController.f29302s;
                if (drawable != null) {
                    alertController.f29303t.setImageDrawable(drawable);
                } else {
                    alertController.f29304u.setPadding(alertController.f29303t.getPaddingLeft(), alertController.f29303t.getPaddingTop(), alertController.f29303t.getPaddingRight(), alertController.f29303t.getPaddingBottom());
                    alertController.f29303t.setVisibility(8);
                }
            }
        }
        boolean z11 = viewGroup.getVisibility() != 8;
        int i13 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z12 = viewGroupB3.getVisibility() != 8;
        if (!z12 && (viewFindViewById = viewGroupB2.findViewById(com.apple.android.music.R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i13 != 0) {
            NestedScrollView nestedScrollView2 = alertController.f29301r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (alertController.f29289e == null && alertController.f29290f == null) ? null : viewGroupB.findViewById(com.apple.android.music.R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(com.apple.android.music.R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController.RecycleListView recycleListView = alertController.f29290f;
        if (recycleListView != null && (!z12 || i13 == 0)) {
            recycleListView.setPadding(recycleListView.getPaddingLeft(), i13 != 0 ? recycleListView.getPaddingTop() : recycleListView.f29309a, recycleListView.getPaddingRight(), z12 ? recycleListView.getPaddingBottom() : recycleListView.f29310b);
        }
        if (!z11) {
            View view2 = alertController.f29290f;
            if (view2 == null) {
                view2 = alertController.f29301r;
            }
            if (view2 != null) {
                int i14 = z12 ? i12 : 0;
                View viewFindViewById11 = window.findViewById(com.apple.android.music.R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(com.apple.android.music.R.id.scrollIndicatorDown);
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                E.e.b(view2, i13 | i14, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController.RecycleListView recycleListView2 = alertController.f29290f;
        if (recycleListView2 == null || (listAdapter = alertController.f29306x) == null) {
            return;
        }
        recycleListView2.setAdapter(listAdapter);
        int i15 = alertController.f29307y;
        if (i15 > -1) {
            recycleListView2.setItemChecked(i15, true);
            recycleListView2.setSelection(i15);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f29339f.f29301r;
        if (nestedScrollView == null || !nestedScrollView.c(keyEvent)) {
            return super.onKeyDown(i10, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f29339f.f29301r;
        if (nestedScrollView == null || !nestedScrollView.c(keyEvent)) {
            return super.onKeyUp(i10, keyEvent);
        }
        return true;
    }

    @Override // p212k.r, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f29339f;
        alertController.f29288d = charSequence;
        TextView textView = alertController.f29304u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
