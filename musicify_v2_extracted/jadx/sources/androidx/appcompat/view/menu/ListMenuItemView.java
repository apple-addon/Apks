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
import com.google.android.exoplayer2.C;
import p330q.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Drawable f29355H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f29356L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public LayoutInflater f29357M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f29358Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f29359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f29360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f29361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f29362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f29363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f29364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f29365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f29366h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f29367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f29368k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Context f29369x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29370y;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f29357M == null) {
            this.f29357M = LayoutInflater.from(getContext());
        }
        return this.f29357M;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f29365g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f29366h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f29366h.getLayoutParams();
        rect.top = this.f29366h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    @Override // androidx.appcompat.view.menu.k.a
    public final void c(h hVar) {
        boolean z10;
        int i10;
        String string;
        boolean z11;
        this.f29359a = hVar;
        setVisibility(hVar.isVisible() ? 0 : 8);
        setTitle(hVar.f29461e);
        setCheckable(hVar.isCheckable());
        if (hVar.f29469n.o()) {
            if ((hVar.f29469n.n() ? hVar.f29466j : hVar.f29464h) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        hVar.f29469n.n();
        if (z10) {
            h hVar2 = this.f29359a;
            if (hVar2.f29469n.o()) {
                if ((hVar2.f29469n.n() ? hVar2.f29466j : hVar2.f29464h) != 0) {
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
            TextView textView = this.f29364f;
            h hVar3 = this.f29359a;
            char c10 = hVar3.f29469n.n() ? hVar3.f29466j : hVar3.f29464h;
            if (c10 == 0) {
                string = "";
            } else {
                f fVar = hVar3.f29469n;
                Resources resources = fVar.f29429a.getResources();
                StringBuilder sb2 = new StringBuilder();
                if (ViewConfiguration.get(fVar.f29429a).hasPermanentMenuKey()) {
                    sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i11 = fVar.n() ? hVar3.f29467k : hVar3.f29465i;
                h.a(i11, C.DEFAULT_BUFFER_SEGMENT_SIZE, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                h.a(i11, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                h.a(i11, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                h.a(i11, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                h.a(i11, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                h.a(i11, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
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
        if (this.f29364f.getVisibility() != i10) {
            this.f29364f.setVisibility(i10);
        }
        setIcon(hVar.getIcon());
        setEnabled(hVar.isEnabled());
        setSubMenuArrowVisible(hVar.hasSubMenu());
        setContentDescription(hVar.f29472q);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f29359a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f29368k);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f29362d = textView;
        int i10 = this.l;
        if (i10 != -1) {
            textView.setTextAppearance(this.f29369x, i10);
        }
        this.f29364f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f29365g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f29355H);
        }
        this.f29366h = (ImageView) findViewById(R.id.group_divider);
        this.f29367j = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f29360b != null && this.f29370y) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f29360b.getLayoutParams();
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
        if (!z10 && this.f29361c == null && this.f29363e == null) {
            return;
        }
        if ((this.f29359a.f29478x & 4) != 0) {
            if (this.f29361c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f29361c = radioButton;
                LinearLayout linearLayout = this.f29367j;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f29361c;
            view = this.f29363e;
        } else {
            if (this.f29363e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f29363e = checkBox;
                LinearLayout linearLayout2 = this.f29367j;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f29363e;
            view = this.f29361c;
        }
        if (z10) {
            compoundButton.setChecked(this.f29359a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f29363e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f29361c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if ((this.f29359a.f29478x & 4) != 0) {
            if (this.f29361c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f29361c = radioButton;
                LinearLayout linearLayout = this.f29367j;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f29361c;
        } else {
            if (this.f29363e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f29363e = checkBox;
                LinearLayout linearLayout2 = this.f29367j;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f29363e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f29358Q = z10;
        this.f29370y = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f29366h;
        if (imageView != null) {
            imageView.setVisibility((this.f29356L || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f29359a.f29469n.getClass();
        boolean z10 = this.f29358Q;
        if (z10 || this.f29370y) {
            ImageView imageView = this.f29360b;
            if (imageView == null && drawable == null && !this.f29370y) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f29360b = imageView2;
                LinearLayout linearLayout = this.f29367j;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f29370y) {
                this.f29360b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f29360b;
            if (!z10) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f29360b.getVisibility() != 0) {
                this.f29360b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f29362d.getVisibility() != 8) {
                this.f29362d.setVisibility(8);
            }
        } else {
            this.f29362d.setText(charSequence);
            if (this.f29362d.getVisibility() != 0) {
                this.f29362d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        X xF = X.f(getContext(), attributeSet, p191j.a.f59961s, i10);
        this.f29368k = xF.b(5);
        TypedArray typedArray = xF.f68786b;
        this.l = typedArray.getResourceId(1, -1);
        this.f29370y = typedArray.getBoolean(7, false);
        this.f29369x = context;
        this.f29355H = xF.b(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f29356L = typedArrayObtainStyledAttributes.hasValue(0);
        xF.g();
        typedArrayObtainStyledAttributes.recycle();
    }
}
