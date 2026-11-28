package p784o;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import com.apple.android.music.playback.queue.LookupType;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;
import p150H.C1787a;
import p701j.C19253a;
import p806p.MenuItemC21290c;
import p809p2.InterfaceMenuC21506a;
import p809p2.InterfaceMenuItemC21507b;
import p821q.C21678F;
import p821q.C21695X;
import p943x2.AbstractC24880b;

/* JADX INFO: renamed from: o.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20928g extends MenuInflater {

    /* JADX INFO: renamed from: e */
    public static final Class<?>[] f67926e;

    /* JADX INFO: renamed from: f */
    public static final Class<?>[] f67927f;

    /* JADX INFO: renamed from: a */
    public final Object[] f67928a;

    /* JADX INFO: renamed from: b */
    public final Object[] f67929b;

    /* JADX INFO: renamed from: c */
    public final Context f67930c;

    /* JADX INFO: renamed from: d */
    public Object f67931d;

    /* JADX INFO: renamed from: o.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c */
        public static final Class<?>[] f67932c = {MenuItem.class};

        /* JADX INFO: renamed from: a */
        public Object f67933a;

        /* JADX INFO: renamed from: b */
        public Method f67934b;

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Method method = this.f67934b;
            try {
                Class<?> returnType = method.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Object obj = this.f67933a;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                }
                method.invoke(obj, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: o.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: A */
        public CharSequence f67935A;

        /* JADX INFO: renamed from: B */
        public CharSequence f67936B;

        /* JADX INFO: renamed from: a */
        public final Menu f67940a;

        /* JADX INFO: renamed from: h */
        public boolean f67947h;

        /* JADX INFO: renamed from: i */
        public int f67948i;

        /* JADX INFO: renamed from: j */
        public int f67949j;

        /* JADX INFO: renamed from: k */
        public CharSequence f67950k;

        /* JADX INFO: renamed from: l */
        public CharSequence f67951l;

        /* JADX INFO: renamed from: m */
        public int f67952m;

        /* JADX INFO: renamed from: n */
        public char f67953n;

        /* JADX INFO: renamed from: o */
        public int f67954o;

        /* JADX INFO: renamed from: p */
        public char f67955p;

        /* JADX INFO: renamed from: q */
        public int f67956q;

        /* JADX INFO: renamed from: r */
        public int f67957r;

        /* JADX INFO: renamed from: s */
        public boolean f67958s;

        /* JADX INFO: renamed from: t */
        public boolean f67959t;

        /* JADX INFO: renamed from: u */
        public boolean f67960u;

        /* JADX INFO: renamed from: v */
        public int f67961v;

        /* JADX INFO: renamed from: w */
        public int f67962w;

        /* JADX INFO: renamed from: x */
        public String f67963x;

        /* JADX INFO: renamed from: y */
        public String f67964y;

        /* JADX INFO: renamed from: z */
        public AbstractC24880b f67965z;

        /* JADX INFO: renamed from: C */
        public ColorStateList f67937C = null;

        /* JADX INFO: renamed from: D */
        public PorterDuff.Mode f67938D = null;

        /* JADX INFO: renamed from: b */
        public int f67941b = 0;

        /* JADX INFO: renamed from: c */
        public int f67942c = 0;

        /* JADX INFO: renamed from: d */
        public int f67943d = 0;

        /* JADX INFO: renamed from: e */
        public int f67944e = 0;

        /* JADX INFO: renamed from: f */
        public boolean f67945f = true;

        /* JADX INFO: renamed from: g */
        public boolean f67946g = true;

        public b(Menu menu) {
            this.f67940a = menu;
        }

        /* JADX INFO: renamed from: a */
        public final <T> T m27509a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C20928g.this.f67930c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m27510b(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f67958s).setVisible(this.f67959t).setEnabled(this.f67960u).setCheckable(this.f67957r >= 1).setTitleCondensed(this.f67951l).setIcon(this.f67952m);
            int i10 = this.f67961v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            String str = this.f67964y;
            C20928g c20928g = C20928g.this;
            if (str != null) {
                if (c20928g.f67930c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                if (c20928g.f67931d == null) {
                    c20928g.f67931d = C20928g.m27507a(c20928g.f67930c);
                }
                Object obj = c20928g.f67931d;
                String str2 = this.f67964y;
                a aVar = new a();
                aVar.f67933a = obj;
                Class<?> cls = obj.getClass();
                try {
                    aVar.f67934b = cls.getMethod(str2, a.f67932c);
                    menuItem.setOnMenuItemClickListener(aVar);
                } catch (Exception e10) {
                    StringBuilder sbM3022h = C1787a.m3022h("Couldn't resolve menu item onClick handler ", str2, " in class ");
                    sbM3022h.append(cls.getName());
                    InflateException inflateException = new InflateException(sbM3022h.toString());
                    inflateException.initCause(e10);
                    throw inflateException;
                }
            }
            if (this.f67957r >= 2) {
                if (menuItem instanceof C8608h) {
                    ((C8608h) menuItem).m11265d(true);
                } else if (menuItem instanceof MenuItemC21290c) {
                    MenuItemC21290c menuItemC21290c = (MenuItemC21290c) menuItem;
                    try {
                        Method method = menuItemC21290c.f69157e;
                        InterfaceMenuItemC21507b interfaceMenuItemC21507b = menuItemC21290c.f69156d;
                        if (method == null) {
                            menuItemC21290c.f69157e = interfaceMenuItemC21507b.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        menuItemC21290c.f69157e.invoke(interfaceMenuItemC21507b, Boolean.TRUE);
                    } catch (Exception unused) {
                    }
                }
            }
            String str3 = this.f67963x;
            if (str3 != null) {
                menuItem.setActionView((View) m27509a(str3, C20928g.f67926e, c20928g.f67928a));
                z10 = true;
            }
            int i11 = this.f67962w;
            if (i11 > 0 && !z10) {
                menuItem.setActionView(i11);
            }
            AbstractC24880b abstractC24880b = this.f67965z;
            if (abstractC24880b != null && (menuItem instanceof InterfaceMenuItemC21507b)) {
                ((InterfaceMenuItemC21507b) menuItem).mo11268h(abstractC24880b);
            }
            CharSequence charSequence = this.f67935A;
            boolean z11 = menuItem instanceof InterfaceMenuItemC21507b;
            if (z11) {
                ((InterfaceMenuItemC21507b) menuItem).setContentDescription(charSequence);
            } else {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.f67936B;
            if (z11) {
                ((InterfaceMenuItemC21507b) menuItem).setTooltipText(charSequence2);
            } else {
                menuItem.setTooltipText(charSequence2);
            }
            char c10 = this.f67953n;
            int i12 = this.f67954o;
            if (z11) {
                ((InterfaceMenuItemC21507b) menuItem).setAlphabeticShortcut(c10, i12);
            } else {
                menuItem.setAlphabeticShortcut(c10, i12);
            }
            char c11 = this.f67955p;
            int i13 = this.f67956q;
            if (z11) {
                ((InterfaceMenuItemC21507b) menuItem).setNumericShortcut(c11, i13);
            } else {
                menuItem.setNumericShortcut(c11, i13);
            }
            PorterDuff.Mode mode = this.f67938D;
            if (mode != null) {
                if (z11) {
                    ((InterfaceMenuItemC21507b) menuItem).setIconTintMode(mode);
                } else {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.f67937C;
            if (colorStateList != null) {
                if (z11) {
                    ((InterfaceMenuItemC21507b) menuItem).setIconTintList(colorStateList);
                } else {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f67926e = clsArr;
        f67927f = clsArr;
    }

    public C20928g(Context context) {
        super(context);
        this.f67930c = context;
        Object[] objArr = {context};
        this.f67928a = objArr;
        this.f67929b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public static Object m27507a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m27507a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [o.g] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: b */
    public final void m27508b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ?? r10;
        int i10;
        ?? r11;
        ColorStateList colorStateList;
        b bVar = new b(menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            r10 = 1;
            i10 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == r10) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i10) {
                if (!z11) {
                    String name2 = xmlResourceParser.getName();
                    boolean zEquals = name2.equals("group");
                    C20928g c20928g = C20928g.this;
                    if (zEquals) {
                        ?? ObtainStyledAttributes = c20928g.f67930c.obtainStyledAttributes(attributeSet, C19253a.f61528q);
                        bVar.f67941b = ObtainStyledAttributes.getResourceId(r10, 0);
                        bVar.f67942c = ObtainStyledAttributes.getInt(3, 0);
                        bVar.f67943d = ObtainStyledAttributes.getInt(4, 0);
                        bVar.f67944e = ObtainStyledAttributes.getInt(5, 0);
                        bVar.f67945f = ObtainStyledAttributes.getBoolean(2, r10);
                        bVar.f67946g = ObtainStyledAttributes.getBoolean(0, r10);
                        ObtainStyledAttributes.recycle();
                    } else if (name2.equals(LookupType.ITEM)) {
                        C21695X c21695xM28379e = C21695X.m28379e(c20928g.f67930c, attributeSet, C19253a.f61529r);
                        TypedArray typedArray = c21695xM28379e.f70481b;
                        bVar.f67948i = typedArray.getResourceId(2, 0);
                        bVar.f67949j = (typedArray.getInt(5, bVar.f67942c) & (-65536)) | (typedArray.getInt(6, bVar.f67943d) & 65535);
                        bVar.f67950k = typedArray.getText(7);
                        bVar.f67951l = typedArray.getText(8);
                        bVar.f67952m = typedArray.getResourceId(0, 0);
                        String string = typedArray.getString(9);
                        bVar.f67953n = string == null ? (char) 0 : string.charAt(0);
                        bVar.f67954o = typedArray.getInt(16, 4096);
                        String string2 = typedArray.getString(10);
                        bVar.f67955p = string2 == null ? (char) 0 : string2.charAt(0);
                        bVar.f67956q = typedArray.getInt(20, 4096);
                        if (typedArray.hasValue(11)) {
                            bVar.f67957r = typedArray.getBoolean(11, false) ? 1 : 0;
                        } else {
                            bVar.f67957r = bVar.f67944e;
                        }
                        bVar.f67958s = typedArray.getBoolean(3, false);
                        bVar.f67959t = typedArray.getBoolean(4, bVar.f67945f);
                        bVar.f67960u = typedArray.getBoolean(1, bVar.f67946g);
                        bVar.f67961v = typedArray.getInt(21, -1);
                        bVar.f67964y = typedArray.getString(12);
                        bVar.f67962w = typedArray.getResourceId(13, 0);
                        bVar.f67963x = typedArray.getString(15);
                        String string3 = typedArray.getString(14);
                        if (string3 != null && bVar.f67962w == 0 && bVar.f67963x == null) {
                            bVar.f67965z = (AbstractC24880b) bVar.m27509a(string3, f67927f, c20928g.f67929b);
                        } else {
                            bVar.f67965z = null;
                        }
                        bVar.f67935A = typedArray.getText(17);
                        bVar.f67936B = typedArray.getText(22);
                        if (typedArray.hasValue(19)) {
                            bVar.f67938D = C21678F.m28338c(typedArray.getInt(19, -1), bVar.f67938D);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            bVar.f67938D = null;
                        }
                        if (typedArray.hasValue(18)) {
                            bVar.f67937C = c21695xM28379e.m28381a(18);
                        } else {
                            bVar.f67937C = colorStateList;
                        }
                        c21695xM28379e.m28385g();
                        bVar.f67947h = false;
                        xmlResourceParser = xmlResourceParser;
                        r11 = 1;
                    } else if (name2.equals("menu")) {
                        r11 = 1;
                        bVar.f67947h = true;
                        SubMenu subMenuAddSubMenu = bVar.f67940a.addSubMenu(bVar.f67941b, bVar.f67948i, bVar.f67949j, bVar.f67950k);
                        bVar.m27510b(subMenuAddSubMenu.getItem());
                        xmlResourceParser = xmlResourceParser;
                        m27508b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlResourceParser = xmlResourceParser;
                        r11 = 1;
                        str = name2;
                        z11 = true;
                    }
                }
                r11 = r10;
                z10 = z10;
            } else if (eventType != 3) {
                r11 = r10;
                z10 = z10;
            } else {
                String name3 = xmlResourceParser.getName();
                if (z11 && name3.equals(str)) {
                    xmlResourceParser = xmlResourceParser;
                    r11 = r10;
                    z11 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        bVar.f67941b = 0;
                        bVar.f67942c = 0;
                        bVar.f67943d = 0;
                        bVar.f67944e = 0;
                        bVar.f67945f = r10;
                        bVar.f67946g = r10;
                    } else if (name3.equals(LookupType.ITEM)) {
                        if (!bVar.f67947h) {
                            AbstractC24880b abstractC24880b = bVar.f67965z;
                            if (abstractC24880b == null || !abstractC24880b.hasSubMenu()) {
                                bVar.f67947h = r10;
                                bVar.m27510b(bVar.f67940a.add(bVar.f67941b, bVar.f67948i, bVar.f67949j, bVar.f67950k));
                            } else {
                                bVar.f67947h = r10;
                                bVar.m27510b(bVar.f67940a.addSubMenu(bVar.f67941b, bVar.f67948i, bVar.f67949j, bVar.f67950k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        ?? r12 = r10;
                        z10 = r12 == true ? 1 : 0;
                        r11 = r12;
                    }
                    r11 = r10;
                    z10 = z10;
                }
            }
            eventType = xmlResourceParser.next();
            r10 = r11;
            i10 = 2;
            z10 = z10;
            z11 = z11;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i10, Menu menu) {
        if (!(menu instanceof InterfaceMenuC21506a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f67930c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof C8606f) {
                    C8606f c8606f = (C8606f) menu;
                    if (!c8606f.f29867p) {
                        c8606f.m11257y();
                        z10 = true;
                    }
                }
                m27508b(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((C8606f) menu).m11256x();
                }
                layout.close();
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z10) {
                ((C8606f) menu).m11256x();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
