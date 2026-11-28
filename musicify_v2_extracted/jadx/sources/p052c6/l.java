package p052c6;

import F9.c;
import Gj.A;
import J3.C;
import Z5.f;
import Z5.r;
import Z5.s;
import Z5.t;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import org.xmlpull.v1.XmlPullParserException;
import p042bi.v;
import p178i6.k;
import p276n6.g;
import p276n6.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f36597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f36598b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements h.a<Uri> {
        @Override // c6.h.a
        public final h a(Object obj, k kVar) {
            Uri uri = (Uri) obj;
            if (kotlin.jvm.internal.l.c(uri.getScheme(), "android.resource")) {
                return new l(uri, kVar);
            }
            return null;
        }
    }

    public l(Uri uri, k kVar) {
        this.f36597a = uri;
        this.f36598b = kVar;
    }

    @Override // p052c6.h
    public final Object a(Continuation<? super g> continuation) throws XmlPullParserException, IOException {
        Integer numQ;
        Drawable drawable;
        Uri uri = this.f36597a;
        String authority = uri.getAuthority();
        if (authority != null) {
            if (A.Q(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) v.m0(uri.getPathSegments());
                if (str == null || (numQ = Gj.v.q(str)) == null) {
                    throw new IllegalStateException(C.e(uri, "Invalid android.resource URI: "));
                }
                int iIntValue = numQ.intValue();
                k kVar = this.f36598b;
                Context context = kVar.f59636a;
                Resources resources = authority.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                boolean z10 = true;
                resources.getValue(iIntValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String strB = g.b(MimeTypeMap.getSingleton(), charSequence.subSequence(A.R(charSequence, '/', 0, 6), charSequence.length()).toString());
                if (!kotlin.jvm.internal.l.c(strB, AppleHeaderName.ContentTypeTextXml)) {
                    TypedValue typedValue2 = new TypedValue();
                    return new m(new t(wk.v.b(wk.v.f(resources.openRawResource(iIntValue, typedValue2))), new r(context), new s(typedValue2.density)), strB, f.DISK);
                }
                if (authority.equals(context.getPackageName())) {
                    drawable = Bj.a.f(context, iIntValue);
                    if (drawable == null) {
                        throw new IllegalStateException(c.a(iIntValue, "Invalid resource ID: ").toString());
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
                    ThreadLocal<TypedValue> threadLocal = p253m2.g.f65057a;
                    drawable = resources.getDrawable(iIntValue, theme);
                    if (drawable == null) {
                        throw new IllegalStateException(c.a(iIntValue, "Invalid resource ID: ").toString());
                    }
                }
                if (!(drawable instanceof VectorDrawable) && !(drawable instanceof p451w5.f)) {
                    z10 = false;
                }
                if (z10) {
                    drawable = new BitmapDrawable(context.getResources(), i.a(drawable, kVar.f59637b, kVar.f59639d, kVar.f59640e, kVar.f59641f));
                }
                return new f(drawable, z10, f.DISK);
            }
        }
        throw new IllegalStateException(C.e(uri, "Invalid android.resource URI: "));
    }
}
