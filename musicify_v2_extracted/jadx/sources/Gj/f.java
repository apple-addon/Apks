package Gj;

import Nj.C1722s;
import O.D0;
import Re.Q;
import X.C2677d;
import android.os.Build;
import android.util.Log;
import com.apple.android.music.remoteclient.generated.CommandInfoProtobuf;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.P5;
import java.io.File;
import java.io.IOException;
import java.util.List;
import p268mh.C5512i;
import p268mh.C5521s;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f implements Q, Ic.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5547a;

    public /* synthetic */ f(int i10) {
        this.f5547a = i10;
    }

    public static final boolean d(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (kotlin.jvm.internal.l.h(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    public static final CommandInfoProtobuf e(SupportedCommandsProtobuf supportedCommandsProtobuf, CommandProtobuf forCommand) {
        kotlin.jvm.internal.l.g(supportedCommandsProtobuf, "<this>");
        kotlin.jvm.internal.l.g(forCommand, "forCommand");
        int supportedCommandCount = supportedCommandsProtobuf.getSupportedCommandCount();
        int i10 = 0;
        while (true) {
            if (i10 >= supportedCommandCount) {
                return null;
            }
            List<CommandInfoProtobuf> supportedCommandList = supportedCommandsProtobuf.getSupportedCommandList();
            CommandInfoProtobuf commandInfoProtobuf = supportedCommandList != null ? supportedCommandList.get(i10) : null;
            if ((commandInfoProtobuf != null ? commandInfoProtobuf.getCommand() : null) == forCommand) {
                return commandInfoProtobuf;
            }
            i10++;
        }
    }

    public static final double f(double d10, Hj.c cVar, Hj.c targetUnit) {
        kotlin.jvm.internal.l.g(targetUnit, "targetUnit");
        long jConvert = targetUnit.a().convert(1L, cVar.a());
        return jConvert > 0 ? d10 * jConvert : d10 / cVar.a().convert(1L, targetUnit.a());
    }

    public static final long g(long j10, Hj.c sourceUnit, Hj.c targetUnit) {
        kotlin.jvm.internal.l.g(sourceUnit, "sourceUnit");
        kotlin.jvm.internal.l.g(targetUnit, "targetUnit");
        return targetUnit.a().convert(j10, sourceUnit.a());
    }

    public static final long h(long j10, Hj.c sourceUnit, Hj.c targetUnit) {
        kotlin.jvm.internal.l.g(sourceUnit, "sourceUnit");
        kotlin.jvm.internal.l.g(targetUnit, "targetUnit");
        return targetUnit.a().convert(j10, sourceUnit.a());
    }

    public static final float i(C2677d c2677d) {
        return c2677d.n().a() == D0.Horizontal ? Float.intBitsToFloat((int) (c2677d.r() >> 32)) : Float.intBitsToFloat((int) (c2677d.r() & 4294967295L));
    }

    public static final U5.r j(U5.z zVar) {
        kotlin.jvm.internal.l.g(zVar, "<this>");
        return new U5.r(zVar.f22169a, zVar.f22187t);
    }

    public static O0.i k(O0.i iVar, C5525w state, float f10, int i10) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(state, "state");
        return iVar.d1(new C5521s(state, f10));
    }

    public static final boolean l(C2677d c2677d, float f10) {
        boolean zB = c2677d.n().b();
        boolean z10 = (c2677d.s() ? -f10 : i(c2677d)) > 0.0f;
        return (z10 && zB) || !(z10 || zB);
    }

    public static final C5525w m(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-1050971784);
        float f10 = C5512i.f65561a;
        boolean z10 = Build.VERSION.SDK_INT >= 31;
        interfaceC6988n.P(1226086627);
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = new C5525w(z10);
            interfaceC6988n.t(objA);
        }
        C5525w c5525w = (C5525w) objA;
        interfaceC6988n.J();
        c5525w.f65611b.setValue(Boolean.valueOf(z10));
        interfaceC6988n.J();
        return c5525w;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object n(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf, p381sa.f fVar, p150gi.c cVar) {
        p340qa.a aVar;
        if (cVar instanceof p340qa.a) {
            aVar = (p340qa.a) cVar;
            int i10 = aVar.f74159b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f74159b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new p340qa.a(cVar);
            }
        } else {
            aVar = new p340qa.a(cVar);
        }
        Object obj = aVar.f74158a;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f74159b;
        if (i11 == 0) {
            p020ai.r.b(obj);
            aVar.f74159b = 1;
            Object objE = fVar.e(mediaRemoteMessageProtobuf, aVar);
            return objE == obj2 ? obj2 : objE;
        }
        if (i11 == 1) {
            p020ai.r.b(obj);
            return obj;
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        C1722s c1722s = new C1722s();
        c1722s.m0(obj);
        return c1722s;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f5547a) {
            case 3:
                return Boolean.valueOf(((P5) L5.f53551b.get()).c());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).h());
        }
    }

    @Override // Ic.l
    public Ic.c b(Ic.i iVar) {
        return Ic.c.SOURCE;
    }

    @Override // Ic.d
    public boolean c(Object obj, File file, Ic.i iVar) throws Throwable {
        try {
            p103ed.a.d(((Vc.c) ((Kc.v) obj).get()).f24119a.f24129a.f24131a.f5283d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("GifEncoder", 5);
            return false;
        }
    }
}
