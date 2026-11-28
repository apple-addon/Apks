package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import p468x2.AbstractC6758b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p313p2.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public AbstractC6758b f29454A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f29455B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f29461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f29462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f29463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f29464h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f29466j;
    public Drawable l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f29469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m f29470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f29471p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f29472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f29473r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29479y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f29480z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29465i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f29467k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f29468m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f29474s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f29475t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f29476u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f29477v = false;
    public boolean w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29478x = 16;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f29456C = false;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements AbstractC6758b.InterfaceC0882b {
        public a() {
        }
    }

    public h(f fVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f29469n = fVar;
        this.f29457a = i11;
        this.f29458b = i10;
        this.f29459c = i12;
        this.f29460d = i13;
        this.f29461e = charSequence;
        this.f29479y = i14;
    }

    public static void a(int i10, int i11, String str, StringBuilder sb2) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    public final Drawable b(Drawable drawable) {
        if (drawable != null && this.w && (this.f29476u || this.f29477v)) {
            drawable = drawable.mutate();
            if (this.f29476u) {
                drawable.setTintList(this.f29474s);
            }
            if (this.f29477v) {
                drawable.setTintMode(this.f29475t);
            }
            this.w = false;
        }
        return drawable;
    }

    public final boolean c() {
        AbstractC6758b abstractC6758b;
        if ((this.f29479y & 8) != 0) {
            if (this.f29480z == null && (abstractC6758b = this.f29454A) != null) {
                this.f29480z = abstractC6758b.onCreateActionView(this);
            }
            if (this.f29480z != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f29479y & 8) == 0) {
            return false;
        }
        if (this.f29480z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f29455B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f29469n.d(this);
        }
        return false;
    }

    public final void d(boolean z10) {
        this.f29478x = (z10 ? 4 : 0) | (this.f29478x & (-5));
    }

    public final void e(boolean z10) {
        if (z10) {
            this.f29478x |= 32;
        } else {
            this.f29478x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!c()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f29455B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f29469n.f(this);
        }
        return false;
    }

    @Override // p313p2.b
    public final AbstractC6758b f() {
        return this.f29454A;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f29480z;
        if (view != null) {
            return view;
        }
        AbstractC6758b abstractC6758b = this.f29454A;
        if (abstractC6758b == null) {
            return null;
        }
        View viewOnCreateActionView = abstractC6758b.onCreateActionView(this);
        this.f29480z = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f29467k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f29466j;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f29472q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f29458b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.l;
        if (drawable != null) {
            return b(drawable);
        }
        int i10 = this.f29468m;
        if (i10 == 0) {
            return null;
        }
        Drawable drawableF = Bj.a.f(this.f29469n.f29429a, i10);
        this.f29468m = 0;
        this.l = drawableF;
        return b(drawableF);
    }

    @Override // p313p2.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f29474s;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f29475t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f29463g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.f29457a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f29465i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f29464h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f29459c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f29470o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.f29461e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f29462f;
        return charSequence != null ? charSequence : this.f29461e;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f29473r;
    }

    @Override // p313p2.b
    public final p313p2.b h(AbstractC6758b abstractC6758b) {
        AbstractC6758b abstractC6758b2 = this.f29454A;
        if (abstractC6758b2 != null) {
            abstractC6758b2.reset();
        }
        this.f29480z = null;
        this.f29454A = abstractC6758b;
        this.f29469n.p(true);
        AbstractC6758b abstractC6758b3 = this.f29454A;
        if (abstractC6758b3 != null) {
            abstractC6758b3.setVisibilityListener(new a());
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f29470o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f29456C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f29478x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f29478x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f29478x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        AbstractC6758b abstractC6758b = this.f29454A;
        if (abstractC6758b == null || !abstractC6758b.overridesItemVisibility()) {
            return (this.f29478x & 8) == 0;
        }
        return (this.f29478x & 8) == 0 && this.f29454A.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i10;
        this.f29480z = view;
        this.f29454A = null;
        if (view != null && view.getId() == -1 && (i10 = this.f29457a) > 0) {
            view.setId(i10);
        }
        f fVar = this.f29469n;
        fVar.f29439k = true;
        fVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        if (this.f29466j == c10) {
            return this;
        }
        this.f29466j = Character.toLowerCase(c10);
        this.f29469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        int i10 = this.f29478x;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f29478x = i11;
        if (i10 != i11) {
            this.f29469n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        int i10 = this.f29478x;
        if ((i10 & 4) == 0) {
            int i11 = (i10 & (-3)) | (z10 ? 2 : 0);
            this.f29478x = i11;
            if (i10 != i11) {
                this.f29469n.p(false);
            }
            return this;
        }
        f fVar = this.f29469n;
        fVar.getClass();
        ArrayList<h> arrayList = fVar.f29434f;
        int size = arrayList.size();
        fVar.y();
        for (int i12 = 0; i12 < size; i12++) {
            h hVar = arrayList.get(i12);
            if (hVar.f29458b == this.f29458b && (hVar.f29478x & 4) != 0 && hVar.isCheckable()) {
                boolean z11 = hVar == this;
                int i13 = hVar.f29478x;
                int i14 = (z11 ? 2 : 0) | (i13 & (-3));
                hVar.f29478x = i14;
                if (i13 != i14) {
                    hVar.f29469n.p(false);
                }
            }
        }
        fVar.x();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f29478x |= 16;
        } else {
            this.f29478x &= -17;
        }
        this.f29469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f29468m = 0;
        this.l = drawable;
        this.w = true;
        this.f29469n.p(false);
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f29474s = colorStateList;
        this.f29476u = true;
        this.w = true;
        this.f29469n.p(false);
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f29475t = mode;
        this.f29477v = true;
        this.w = true;
        this.f29469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f29463g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        if (this.f29464h == c10) {
            return this;
        }
        this.f29464h = c10;
        this.f29469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f29455B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f29471p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f29464h = c10;
        this.f29466j = Character.toLowerCase(c11);
        this.f29469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f29479y = i10;
        f fVar = this.f29469n;
        fVar.f29439k = true;
        fVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f29461e = charSequence;
        this.f29469n.p(false);
        m mVar = this.f29470o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f29462f = charSequence;
        this.f29469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        int i10 = this.f29478x;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f29478x = i11;
        if (i10 != i11) {
            f fVar = this.f29469n;
            fVar.f29436h = true;
            fVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f29461e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final p313p2.b setContentDescription(CharSequence charSequence) {
        this.f29472q = charSequence;
        this.f29469n.p(false);
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final p313p2.b setTooltipText(CharSequence charSequence) {
        this.f29473r = charSequence;
        this.f29469n.p(false);
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f29466j == c10 && this.f29467k == i10) {
            return this;
        }
        this.f29466j = Character.toLowerCase(c10);
        this.f29467k = KeyEvent.normalizeMetaState(i10);
        this.f29469n.p(false);
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f29464h == c10 && this.f29465i == i10) {
            return this;
        }
        this.f29464h = c10;
        this.f29465i = KeyEvent.normalizeMetaState(i10);
        this.f29469n.p(false);
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f29464h = c10;
        this.f29465i = KeyEvent.normalizeMetaState(i10);
        this.f29466j = Character.toLowerCase(c11);
        this.f29467k = KeyEvent.normalizeMetaState(i11);
        this.f29469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.l = null;
        this.f29468m = i10;
        this.w = true;
        this.f29469n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        setTitle(this.f29469n.f29429a.getString(i10));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        int i11;
        Context context = this.f29469n.f29429a;
        View viewInflate = LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false);
        this.f29480z = viewInflate;
        this.f29454A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i11 = this.f29457a) > 0) {
            viewInflate.setId(i11);
        }
        f fVar = this.f29469n;
        fVar.f29439k = true;
        fVar.p(true);
        return this;
    }
}
