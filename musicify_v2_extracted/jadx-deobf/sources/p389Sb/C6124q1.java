package p389Sb;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.utils.EnumC15481A0;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p170I.C2042A0;
import p368Rb.C5064j;
import p368Rb.C5065k;
import p661h.AbstractC18834c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6124q1 {

    /* JADX INFO: renamed from: Sb.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20663a;

        static {
            int[] iArr = new int[EnumC15481A0.values().length];
            try {
                iArr[EnumC15481A0.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15481A0.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15481A0.REMOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC15481A0.NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC15481A0.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f20663a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6138s1 m8437a(ComponentCallbacksC9028o componentCallbacksC9028o, String str, String str2, InterfaceC21233l interfaceC21233l, C2042A0 c2042a0, InterfaceC21222a interfaceC21222a, int i10) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        InterfaceC21222a c5064j = c2042a0;
        if ((i10 & 8) != 0) {
            c5064j = new C5064j(1);
        }
        if ((i10 & 16) != 0) {
            interfaceC21222a = new C5065k(3);
        }
        C19964F c19964f = new C19964F();
        C19964F c19964f2 = new C19964F();
        C19964F c19964f3 = new C19964F();
        componentCallbacksC9028o.getLifecycle().mo12769a(new C6131r1(componentCallbacksC9028o, c19964f3, c19964f2, c19964f, str, str3, interfaceC21233l));
        return new C6138s1(componentCallbacksC9028o, c19964f3, interfaceC21222a, c5064j, c19964f);
    }

    /* JADX INFO: renamed from: b */
    public static final void m8438b(ComponentCallbacksC9028o componentCallbacksC9028o, C19964F<AbstractC18834c<Uri>> c19964f) {
        Uri uriM11633d;
        AbstractC18834c<Uri> abstractC18834c;
        Context contextRequireContext = componentCallbacksC9028o.requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        try {
            File file = new File(contextRequireContext.getExternalFilesDir(null), "image_name");
            if (!file.exists()) {
                file.createNewFile();
            }
            uriM11633d = FileProvider.m11633d(contextRequireContext, file, contextRequireContext.getApplicationContext().getPackageName() + ".provider");
            C19981l.m26524f(uriM11633d, "getUriForFile(...)");
        } catch (IOException unused) {
            uriM11633d = null;
        }
        if (uriM11633d == null || (abstractC18834c = c19964f.f64587a) == null) {
            return;
        }
        abstractC18834c.mo12333a(uriM11633d, null);
    }
}
