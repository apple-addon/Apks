package p298O4;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1467p;
import p138G8.C1592m;
import p149Gj.C1732w;
import p361R4.C5018o;

/* JADX INFO: renamed from: O4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@AbstractC4361S.b("activity")
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, m26487d2 = {"LO4/b;", "LO4/S;", "LO4/b$a;", CarrierLinkQueryParameters.ADAM_ID, "b", "navigation-runtime_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class C4369b extends AbstractC4361S<a> {

    /* JADX INFO: renamed from: c */
    public final Context f14896c;

    /* JADX INFO: renamed from: d */
    public final Activity f14897d;

    /* JADX INFO: renamed from: O4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C4350G {

        /* JADX INFO: renamed from: g */
        public Intent f14898g;

        /* JADX INFO: renamed from: h */
        public String f14899h;

        public a() {
            throw null;
        }

        /* JADX INFO: renamed from: u */
        public static String m6709u(Context context, String str) {
            if (str == null) {
                return null;
            }
            String packageName = context.getPackageName();
            C19981l.m26524f(packageName, "getPackageName(...)");
            return C1732w.m2970B(str, "${applicationId}", packageName);
        }

        @Override // p298O4.C4350G
        public final boolean equals(Object obj) {
            boolean zFilterEquals;
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof a) && super.equals(obj)) {
                Intent intent = this.f14898g;
                if (intent != null) {
                    zFilterEquals = intent.filterEquals(((a) obj).f14898g);
                } else {
                    zFilterEquals = ((a) obj).f14898g == null;
                }
                if (zFilterEquals && C19981l.m26521c(this.f14899h, ((a) obj).f14899h)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p298O4.C4350G
        public final int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.f14898g;
            int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.f14899h;
            return iFilterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // p298O4.C4350G
        /* JADX INFO: renamed from: s */
        public final void mo6667s(Context context, AttributeSet attributeSet) {
            super.mo6667s(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, C4364V.f14892a);
            C19981l.m26524f(typedArrayObtainAttributes, "obtainAttributes(...)");
            String strM6709u = m6709u(context, typedArrayObtainAttributes.getString(4));
            if (this.f14898g == null) {
                this.f14898g = new Intent();
            }
            Intent intent = this.f14898g;
            C19981l.m26522d(intent);
            intent.setPackage(strM6709u);
            String string = typedArrayObtainAttributes.getString(0);
            if (string != null) {
                if (string.charAt(0) == '.') {
                    string = context.getPackageName() + string;
                }
                ComponentName componentName = new ComponentName(context, string);
                if (this.f14898g == null) {
                    this.f14898g = new Intent();
                }
                Intent intent2 = this.f14898g;
                C19981l.m26522d(intent2);
                intent2.setComponent(componentName);
            }
            String string2 = typedArrayObtainAttributes.getString(1);
            if (this.f14898g == null) {
                this.f14898g = new Intent();
            }
            Intent intent3 = this.f14898g;
            C19981l.m26522d(intent3);
            intent3.setAction(string2);
            String strM6709u2 = m6709u(context, typedArrayObtainAttributes.getString(2));
            if (strM6709u2 != null) {
                Uri uri = Uri.parse(strM6709u2);
                if (this.f14898g == null) {
                    this.f14898g = new Intent();
                }
                Intent intent4 = this.f14898g;
                C19981l.m26522d(intent4);
                intent4.setData(uri);
            }
            this.f14899h = m6709u(context, typedArrayObtainAttributes.getString(3));
            typedArrayObtainAttributes.recycle();
        }

        @Override // p298O4.C4350G
        public final String toString() {
            Intent intent = this.f14898g;
            ComponentName component = intent != null ? intent.getComponent() : null;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            if (component != null) {
                sb2.append(" class=");
                sb2.append(component.getClassName());
            } else {
                Intent intent2 = this.f14898g;
                String action = intent2 != null ? intent2.getAction() : null;
                if (action != null) {
                    sb2.append(" action=");
                    sb2.append(action);
                }
            }
            String string = sb2.toString();
            C19981l.m26524f(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: O4.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements AbstractC4361S.a {

        /* JADX INFO: renamed from: a */
        public final int f14900a;

        public b(int i10) {
            this.f14900a = i10;
        }
    }

    public C4369b(Context context) {
        this.f14896c = context;
        for (Object obj : C1467p.m2508x(new C4368a(0), context)) {
            if (((Context) obj) instanceof Activity) {
                this.f14897d = (Activity) obj;
            }
        }
        obj = null;
        this.f14897d = (Activity) obj;
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: a */
    public final C4350G mo5671a() {
        return new a(this);
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: c */
    public final C4350G mo6692c(C4350G c4350g, Bundle bundle, C4355L c4355l, AbstractC4361S.a aVar) {
        Intent intent;
        int intExtra;
        a aVar2 = (a) c4350g;
        Intent intent2 = aVar2.f14898g;
        C5018o c5018o = aVar2.f14820b;
        if (intent2 == null) {
            throw new IllegalStateException(C1592m.m2677b(c5018o.f17135e, " does not have an Intent set.", new StringBuilder("Destination ")).toString());
        }
        Intent intent3 = new Intent(aVar2.f14898g);
        if (bundle != null) {
            intent3.putExtras(bundle);
            String str = aVar2.f14899h;
            if (str != null && str.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    C19981l.m26522d(strGroup);
                    if (!bundle.containsKey(strGroup)) {
                        throw new IllegalArgumentException(("Could not find " + strGroup + " in " + bundle + " to fill data pattern " + str).toString());
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    C4385r c4385r = aVar2.m6665g().get(strGroup);
                    AbstractC4357N<Object> abstractC4357N = c4385r != null ? c4385r.f14904a : null;
                    stringBuffer.append(abstractC4357N != null ? abstractC4357N.mo6685f(abstractC4357N.mo6680a(strGroup, bundle)) : Uri.encode(String.valueOf(bundle.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent3.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z10 = aVar instanceof b;
        if (z10) {
            intent3.addFlags(((b) aVar).f14900a);
        }
        Activity activity = this.f14897d;
        if (activity == null) {
            intent3.addFlags(268435456);
        }
        if (c4355l != null && c4355l.f14836a) {
            intent3.addFlags(536870912);
        }
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent3.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent3.putExtra("android-support-navigation:ActivityNavigator:current", c5018o.f17135e);
        Context context = this.f14896c;
        Resources resources = context.getResources();
        if (c4355l != null) {
            int i10 = c4355l.f14843h;
            int i11 = c4355l.f14844i;
            if ((i10 <= 0 || !C19981l.m26521c(resources.getResourceTypeName(i10), "animator")) && (i11 <= 0 || !C19981l.m26521c(resources.getResourceTypeName(i11), "animator"))) {
                intent3.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", i10);
                C19981l.m26522d(intent3.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", i11));
            } else {
                resources.getResourceName(i10);
                resources.getResourceName(i11);
                aVar2.toString();
            }
        }
        if (z10) {
            ((b) aVar).getClass();
            context.startActivity(intent3);
        } else {
            context.startActivity(intent3);
        }
        if (c4355l != null && activity != null) {
            int i12 = c4355l.f14841f;
            int i13 = c4355l.f14842g;
            if ((i12 > 0 && C19981l.m26521c(resources.getResourceTypeName(i12), "animator")) || (i13 > 0 && C19981l.m26521c(resources.getResourceTypeName(i13), "animator"))) {
                resources.getResourceName(i12);
                resources.getResourceName(i13);
                aVar2.toString();
                return null;
            }
            if (i12 >= 0 || i13 >= 0) {
                if (i12 < 0) {
                    i12 = 0;
                }
                activity.overridePendingTransition(i12, i13 >= 0 ? i13 : 0);
            }
        }
        return null;
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: j */
    public final boolean mo6695j() {
        Activity activity = this.f14897d;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
