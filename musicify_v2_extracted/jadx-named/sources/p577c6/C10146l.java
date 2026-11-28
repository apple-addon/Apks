package p577c6;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import bi.C10083v;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import org.xmlpull.v1.XmlPullParserException;
import p041Bj.C0433a;
import p118F9.C1357c;
import p149Gj.C1708A;
import p149Gj.C1731v;
import p195J3.C2448C;
import p523Z5.C8231r;
import p523Z5.C8232s;
import p523Z5.C8233t;
import p523Z5.EnumC8219f;
import p688i6.C19106k;
import p758m2.C20565g;
import p775n6.C20758g;
import p775n6.C20760i;
import p925w5.C24317f;
import p939wk.C24758v;

/* JADX INFO: renamed from: c6.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10146l implements InterfaceC10142h {

    /* JADX INFO: renamed from: a */
    public final Uri f37165a;

    /* JADX INFO: renamed from: b */
    public final C19106k f37166b;

    /* JADX INFO: renamed from: c6.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10142h.a<Uri> {
        @Override // p577c6.InterfaceC10142h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10142h mo14673a(Object obj, C19106k c19106k) {
            Uri uri = (Uri) obj;
            if (C19981l.m26521c(uri.getScheme(), "android.resource")) {
                return new C10146l(uri, c19106k);
            }
            return null;
        }
    }

    public C10146l(Uri uri, C19106k c19106k) {
        this.f37165a = uri;
        this.f37166b = c19106k;
    }

    @Override // p577c6.InterfaceC10142h
    /* JADX INFO: renamed from: a */
    public final Object mo14672a(Continuation<? super AbstractC10141g> continuation) throws XmlPullParserException, IOException {
        Integer numM2967q;
        Drawable drawable;
        Uri uri = this.f37165a;
        String authority = uri.getAuthority();
        if (authority != null) {
            if (C1708A.m2860Q(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) C10083v.m14457m0(uri.getPathSegments());
                if (str == null || (numM2967q = C1731v.m2967q(str)) == null) {
                    throw new IllegalStateException(C2448C.m3856e(uri, "Invalid android.resource URI: "));
                }
                int iIntValue = numM2967q.intValue();
                C19106k c19106k = this.f37166b;
                Context context = c19106k.f61203a;
                Resources resources = authority.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                boolean z10 = true;
                resources.getValue(iIntValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String strM27350b = C20758g.m27350b(MimeTypeMap.getSingleton(), charSequence.subSequence(C1708A.m2861R(charSequence, '/', 0, 6), charSequence.length()).toString());
                if (!C19981l.m26521c(strM27350b, AppleHeaderName.ContentTypeTextXml)) {
                    TypedValue typedValue2 = new TypedValue();
                    return new C10147m(new C8233t(C24758v.m30835b(C24758v.m30839f(resources.openRawResource(iIntValue, typedValue2))), new C8231r(context), new C8232s(typedValue2.density)), strM27350b, EnumC8219f.DISK);
                }
                if (authority.equals(context.getPackageName())) {
                    drawable = C0433a.m810f(context, iIntValue);
                    if (drawable == null) {
                        throw new IllegalStateException(C1357c.m2282a(iIntValue, "Invalid resource ID: ").toString());
                    }
                } else {
                    XmlResourceParser xml = resources.getXml(iIntValue);
                    int next = xml.next();
                    while (next != 2 && next != 1) {
                        next = xml.next();
                    }
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found.");
                    }
                    Resources.Theme theme = context.getTheme();
                    ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
                    drawable = resources.getDrawable(iIntValue, theme);
                    if (drawable == null) {
                        throw new IllegalStateException(C1357c.m2282a(iIntValue, "Invalid resource ID: ").toString());
                    }
                }
                if (!(drawable instanceof VectorDrawable) && !(drawable instanceof C24317f)) {
                    z10 = false;
                }
                if (z10) {
                    drawable = new BitmapDrawable(context.getResources(), C20760i.m27354a(drawable, c19106k.f61204b, c19106k.f61206d, c19106k.f61207e, c19106k.f61208f));
                }
                return new C10140f(drawable, z10, EnumC8219f.DISK);
            }
        }
        throw new IllegalStateException(C2448C.m3856e(uri, "Invalid android.resource URI: "));
    }
}
