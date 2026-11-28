package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import p701j.C19253a;
import p821q.C21695X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC8611k.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: H */
    public final Drawable f29776H;

    /* JADX INFO: renamed from: L */
    public final boolean f29777L;

    /* JADX INFO: renamed from: M */
    public LayoutInflater f29778M;

    /* JADX INFO: renamed from: Q */
    public boolean f29779Q;

    /* JADX INFO: renamed from: a */
    public C8608h f29780a;

    /* JADX INFO: renamed from: b */
    public ImageView f29781b;

    /* JADX INFO: renamed from: c */
    public RadioButton f29782c;

    /* JADX INFO: renamed from: d */
    public TextView f29783d;

    /* JADX INFO: renamed from: e */
    public CheckBox f29784e;

    /* JADX INFO: renamed from: f */
    public TextView f29785f;

    /* JADX INFO: renamed from: g */
    public ImageView f29786g;

    /* JADX INFO: renamed from: h */
    public ImageView f29787h;

    /* JADX INFO: renamed from: j */
    public LinearLayout f29788j;

    /* JADX INFO: renamed from: k */
    public final Drawable f29789k;

    /* JADX INFO: renamed from: l */
    public final int f29790l;

    /* JADX INFO: renamed from: x */
    public final Context f29791x;

    /* JADX INFO: renamed from: y */
    public boolean f29792y;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f29778M == null) {
            this.f29778M = LayoutInflater.from(getContext());
        }
        return this.f29778M;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f29786g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f29787h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f29787h.getLayoutParams();
        rect.top = this.f29787h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    @Override // androidx.appcompat.view.menu.InterfaceC8611k.a
    /* JADX INFO: renamed from: c */
    public final void mo11198c(C8608h c8608h) {
        boolean z10;
        int i10;
        String string;
        boolean z11;
        this.f29780a = c8608h;
        setVisibility(c8608h.isVisible() ? 0 : 8);
        setTitle(c8608h.f29886e);
        setCheckable(c8608h.isCheckable());
        if (c8608h.f29895n.mo11247o()) {
            if ((c8608h.f29895n.mo11246n() ? c8608h.f29891j : c8608h.f29889h) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        c8608h.f29895n.mo11246n();
        if (z10) {
            C8608h c8608h2 = this.f29780a;
            if (c8608h2.f29895n.mo11247o()) {
                if ((c8608h2.f29895n.mo11246n() ? c8608h2.f29891j : c8608h2.f29889h) != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            i10 = z11 ? 0 : 8;
        }
        if (i10 == 0) {
            TextView textView = this.f29785f;
            C8608h c8608h3 = this.f29780a;
            char c10 = c8608h3.f29895n.mo11246n() ? c8608h3.f29891j : c8608h3.f29889h;
            if (c10 == 0) {
                string = "";
            } else {
                C8606f c8606f = c8608h3.f29895n;
                Resources resources = c8606f.f29852a.getResources();
                StringBuilder sb2 = new StringBuilder();
                if (ViewConfiguration.get(c8606f.f29852a).hasPermanentMenuKey()) {
                    sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i11 = c8606f.mo11246n() ? c8608h3.f29892k : c8608h3.f29890i;
                C8608h.m11262a(i11, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                C8608h.m11262a(i11, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                C8608h.m11262a(i11, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                C8608h.m11262a(i11, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                C8608h.m11262a(i11, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                C8608h.m11262a(i11, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                if (c10 == '\b') {
                    sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c10 == '\n') {
                    sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c10 != ' ') {
                    sb2.append(c10);
                } else {
                    sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb2.toString();
            }
            textView.setText(string);
        }
        if (this.f29785f.getVisibility() != i10) {
            this.f29785f.setVisibility(i10);
        }
        setIcon(c8608h.getIcon());
        setEnabled(c8608h.isEnabled());
        setSubMenuArrowVisible(c8608h.hasSubMenu());
        setContentDescription(c8608h.f29898q);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k.a
    public C8608h getItemData() {
        return this.f29780a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f29789k);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f29783d = textView;
        int i10 = this.f29790l;
        if (i10 != -1) {
            textView.setTextAppearance(this.f29791x, i10);
        }
        this.f29785f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f29786g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f29776H);
        }
        this.f29787h = (ImageView) findViewById(R.id.group_divider);
        this.f29788j = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f29781b != null && this.f29792y) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f29781b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f29782c == null && this.f29784e == null) {
            return;
        }
        if ((this.f29780a.f29905x & 4) != 0) {
            if (this.f29782c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f29782c = radioButton;
                LinearLayout linearLayout = this.f29788j;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f29782c;
            view = this.f29784e;
        } else {
            if (this.f29784e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f29784e = checkBox;
                LinearLayout linearLayout2 = this.f29788j;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f29784e;
            view = this.f29782c;
        }
        if (z10) {
            compoundButton.setChecked(this.f29780a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f29784e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f29782c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if ((this.f29780a.f29905x & 4) != 0) {
            if (this.f29782c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f29782c = radioButton;
                LinearLayout linearLayout = this.f29788j;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f29782c;
        } else {
            if (this.f29784e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f29784e = checkBox;
                LinearLayout linearLayout2 = this.f29788j;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f29784e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f29779Q = z10;
        this.f29792y = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f29787h;
        if (imageView != null) {
            imageView.setVisibility((this.f29777L || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f29780a.f29895n.getClass();
        boolean z10 = this.f29779Q;
        if (z10 || this.f29792y) {
            ImageView imageView = this.f29781b;
            if (imageView == null && drawable == null && !this.f29792y) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f29781b = imageView2;
                LinearLayout linearLayout = this.f29788j;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f29792y) {
                this.f29781b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f29781b;
            if (!z10) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f29781b.getVisibility() != 0) {
                this.f29781b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f29783d.getVisibility() != 8) {
                this.f29783d.setVisibility(8);
            }
        } else {
            this.f29783d.setText(charSequence);
            if (this.f29783d.getVisibility() != 0) {
                this.f29783d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        C21695X c21695xM28380f = C21695X.m28380f(getContext(), attributeSet, C19253a.f61530s, i10);
        this.f29789k = c21695xM28380f.m28382b(5);
        TypedArray typedArray = c21695xM28380f.f70481b;
        this.f29790l = typedArray.getResourceId(1, -1);
        this.f29792y = typedArray.getBoolean(7, false);
        this.f29791x = context;
        this.f29776H = c21695xM28380f.m28382b(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f29777L = typedArrayObtainStyledAttributes.hasValue(0);
        c21695xM28380f.m28385g();
        typedArrayObtainStyledAttributes.recycle();
    }
}
