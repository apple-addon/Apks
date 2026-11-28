package O4;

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

/* JADX INFO: renamed from: O4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@S.b("activity")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"LO4/b;", "LO4/S;", "LO4/b$a;", CarrierLinkQueryParameters.ADAM_ID, "b", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class C1792b extends S<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f14708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f14709d;

    /* JADX INFO: renamed from: O4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends G {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Intent f14710g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f14711h;

        public a() {
            throw null;
        }

        public static String u(Context context, String str) {
            if (str == null) {
                return null;
            }
            String packageName = context.getPackageName();
            kotlin.jvm.internal.l.f(packageName, "getPackageName(...)");
            return Gj.w.B(str, "${applicationId}", packageName);
        }

        @Override // O4.G
        public final boolean equals(Object obj) {
            boolean zFilterEquals;
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof a) && super.equals(obj)) {
                Intent intent = this.f14710g;
                if (intent != null) {
                    zFilterEquals = intent.filterEquals(((a) obj).f14710g);
                } else {
                    zFilterEquals = ((a) obj).f14710g == null;
                }
                if (zFilterEquals && kotlin.jvm.internal.l.c(this.f14711h, ((a) obj).f14711h)) {
                    return true;
                }
            }
            return false;
        }

        @Override // O4.G
        public final int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.f14710g;
            int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.f14711h;
            return iFilterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // O4.G
        public final void s(Context context, AttributeSet attributeSet) {
            super.s(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, V.f14704a);
            kotlin.jvm.internal.l.f(typedArrayObtainAttributes, "obtainAttributes(...)");
            String strU = u(context, typedArrayObtainAttributes.getString(4));
            if (this.f14710g == null) {
                this.f14710g = new Intent();
            }
            Intent intent = this.f14710g;
            kotlin.jvm.internal.l.d(intent);
            intent.setPackage(strU);
            String string = typedArrayObtainAttributes.getString(0);
            if (string != null) {
                if (string.charAt(0) == '.') {
                    string = context.getPackageName() + string;
                }
                ComponentName componentName = new ComponentName(context, string);
                if (this.f14710g == null) {
                    this.f14710g = new Intent();
                }
                Intent intent2 = this.f14710g;
                kotlin.jvm.internal.l.d(intent2);
                intent2.setComponent(componentName);
            }
            String string2 = typedArrayObtainAttributes.getString(1);
            if (this.f14710g == null) {
                this.f14710g = new Intent();
            }
            Intent intent3 = this.f14710g;
            kotlin.jvm.internal.l.d(intent3);
            intent3.setAction(string2);
            String strU2 = u(context, typedArrayObtainAttributes.getString(2));
            if (strU2 != null) {
                Uri uri = Uri.parse(strU2);
                if (this.f14710g == null) {
                    this.f14710g = new Intent();
                }
                Intent intent4 = this.f14710g;
                kotlin.jvm.internal.l.d(intent4);
                intent4.setData(uri);
            }
            this.f14711h = u(context, typedArrayObtainAttributes.getString(3));
            typedArrayObtainAttributes.recycle();
        }

        @Override // O4.G
        public final String toString() {
            Intent intent = this.f14710g;
            ComponentName component = intent != null ? intent.getComponent() : null;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            if (component != null) {
                sb2.append(" class=");
                sb2.append(component.getClassName());
            } else {
                Intent intent2 = this.f14710g;
                String action = intent2 != null ? intent2.getAction() : null;
                if (action != null) {
                    sb2.append(" action=");
                    sb2.append(action);
                }
            }
            String string = sb2.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: O4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0147b implements S.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14712a;

        public C0147b(int i10) {
            this.f14712a = i10;
        }
    }

    public C1792b(Context context) {
        this.f14708c = context;
        for (Object obj : Fj.p.x(new C1791a(0), context)) {
            if (((Context) obj) instanceof Activity) {
                this.f14709d = (Activity) obj;
            }
        }
        obj = null;
        this.f14709d = (Activity) obj;
    }

    @Override // O4.S
    public final G a() {
        return new a(this);
    }

    @Override // O4.S
    public final G c(G g10, Bundle bundle, L l, S.a aVar) {
        Intent intent;
        int intExtra;
        a aVar2 = (a) g10;
        Intent intent2 = aVar2.f14710g;
        R4.o oVar = aVar2.f14633b;
        if (intent2 == null) {
            throw new IllegalStateException(G8.m.b(oVar.f16919e, " does not have an Intent set.", new StringBuilder("Destination ")).toString());
        }
        Intent intent3 = new Intent(aVar2.f14710g);
        if (bundle != null) {
            intent3.putExtras(bundle);
            String str = aVar2.f14711h;
            if (str != null && str.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    kotlin.jvm.internal.l.d(strGroup);
                    if (!bundle.containsKey(strGroup)) {
                        throw new IllegalArgumentException(("Could not find " + strGroup + " in " + bundle + " to fill data pattern " + str).toString());
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    r rVar = aVar2.g().get(strGroup);
                    N<Object> n10 = rVar != null ? rVar.f14716a : null;
                    stringBuffer.append(n10 != null ? n10.f(n10.a(strGroup, bundle)) : Uri.encode(String.valueOf(bundle.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent3.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z10 = aVar instanceof C0147b;
        if (z10) {
            intent3.addFlags(((C0147b) aVar).f14712a);
        }
        Activity activity = this.f14709d;
        if (activity == null) {
            intent3.addFlags(268435456);
        }
        if (l != null && l.f14649a) {
            intent3.addFlags(536870912);
        }
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent3.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent3.putExtra("android-support-navigation:ActivityNavigator:current", oVar.f16919e);
        Context context = this.f14708c;
        Resources resources = context.getResources();
        if (l != null) {
            int i10 = l.f14656h;
            int i11 = l.f14657i;
            if ((i10 <= 0 || !kotlin.jvm.internal.l.c(resources.getResourceTypeName(i10), "animator")) && (i11 <= 0 || !kotlin.jvm.internal.l.c(resources.getResourceTypeName(i11), "animator"))) {
                intent3.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", i10);
                kotlin.jvm.internal.l.d(intent3.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", i11));
            } else {
                resources.getResourceName(i10);
                resources.getResourceName(i11);
                aVar2.toString();
            }
        }
        if (z10) {
            ((C0147b) aVar).getClass();
            context.startActivity(intent3);
        } else {
            context.startActivity(intent3);
        }
        if (l != null && activity != null) {
            int i12 = l.f14654f;
            int i13 = l.f14655g;
            if ((i12 > 0 && kotlin.jvm.internal.l.c(resources.getResourceTypeName(i12), "animator")) || (i13 > 0 && kotlin.jvm.internal.l.c(resources.getResourceTypeName(i13), "animator"))) {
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

    @Override // O4.S
    public final boolean j() {
        Activity activity = this.f14709d;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
