package p149Gj;

import ai.C8541r;
import android.os.Build;
import android.util.Log;
import com.apple.android.music.remoteclient.generated.CommandInfoProtobuf;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17013L5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17041P5;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import mh.C20690i;
import mh.C20700s;
import mh.C20704w;
import p169Hj.EnumC2037c;
import p183Ic.C2364i;
import p183Ic.EnumC2358c;
import p183Ic.InterfaceC2367l;
import p225Kc.InterfaceC3281v;
import p292Nj.C4125s;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p371Re.InterfaceC5193Q;
import p424U5.C6657r;
import p424U5.C6665z;
import p450Vc.C7175c;
import p477X.C7541d;
import p622ed.C18268a;
import p984z0.InterfaceC25604n;
import qa.C22776a;
import sa.C23138f;

/* JADX INFO: renamed from: Gj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1715f implements InterfaceC5193Q, InterfaceC2367l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5593a;

    public /* synthetic */ C1715f(int i10) {
        this.f5593a = i10;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m2918d(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (C19981l.m26526h(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final CommandInfoProtobuf m2919e(SupportedCommandsProtobuf supportedCommandsProtobuf, CommandProtobuf forCommand) {
        C19981l.m26525g(supportedCommandsProtobuf, "<this>");
        C19981l.m26525g(forCommand, "forCommand");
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

    /* JADX INFO: renamed from: f */
    public static final double m2920f(double d10, EnumC2037c enumC2037c, EnumC2037c targetUnit) {
        C19981l.m26525g(targetUnit, "targetUnit");
        long jConvert = targetUnit.m3382a().convert(1L, enumC2037c.m3382a());
        return jConvert > 0 ? d10 * jConvert : d10 / enumC2037c.m3382a().convert(1L, targetUnit.m3382a());
    }

    /* JADX INFO: renamed from: g */
    public static final long m2921g(long j10, EnumC2037c sourceUnit, EnumC2037c targetUnit) {
        C19981l.m26525g(sourceUnit, "sourceUnit");
        C19981l.m26525g(targetUnit, "targetUnit");
        return targetUnit.m3382a().convert(j10, sourceUnit.m3382a());
    }

    /* JADX INFO: renamed from: h */
    public static final long m2922h(long j10, EnumC2037c sourceUnit, EnumC2037c targetUnit) {
        C19981l.m26525g(sourceUnit, "sourceUnit");
        C19981l.m26525g(targetUnit, "targetUnit");
        return targetUnit.m3382a().convert(j10, sourceUnit.m3382a());
    }

    /* JADX INFO: renamed from: i */
    public static final float m2923i(C7541d c7541d) {
        return c7541d.m9985n().mo9965a() == EnumC4150D0.Horizontal ? Float.intBitsToFloat((int) (c7541d.m9989r() >> 32)) : Float.intBitsToFloat((int) (c7541d.m9989r() & 4294967295L));
    }

    /* JADX INFO: renamed from: j */
    public static final C6657r m2924j(C6665z c6665z) {
        C19981l.m26525g(c6665z, "<this>");
        return new C6657r(c6665z.f22452a, c6665z.f22471t);
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC4280i m2925k(InterfaceC4280i interfaceC4280i, C20704w state, float f10, int i10) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        C19981l.m26525g(interfaceC4280i, "<this>");
        C19981l.m26525g(state, "state");
        return interfaceC4280i.mo6436d1(new C20700s(state, f10));
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m2926l(C7541d c7541d, float f10) {
        boolean zMo9966b = c7541d.m9985n().mo9966b();
        boolean z10 = (c7541d.m9990s() ? -f10 : m2923i(c7541d)) > 0.0f;
        return (z10 && zMo9966b) || !(z10 || zMo9966b);
    }

    /* JADX INFO: renamed from: m */
    public static final C20704w m2927m(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-1050971784);
        float f10 = C20690i.f67217a;
        boolean z10 = Build.VERSION.SDK_INT >= 31;
        interfaceC25604n.mo31810P(1226086627);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C20704w(z10);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C20704w c20704w = (C20704w) objMo31795A;
        interfaceC25604n.mo31804J();
        c20704w.f67267b.setValue(Boolean.valueOf(z10));
        interfaceC25604n.mo31804J();
        return c20704w;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public static final Object m2928n(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf, C23138f c23138f, AbstractC18775c abstractC18775c) {
        C22776a c22776a;
        if (abstractC18775c instanceof C22776a) {
            c22776a = (C22776a) abstractC18775c;
            int i10 = c22776a.f75867b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22776a.f75867b = i10 - Integer.MIN_VALUE;
            } else {
                c22776a = new C22776a(abstractC18775c);
            }
        } else {
            c22776a = new C22776a(abstractC18775c);
        }
        Object obj = c22776a.f75866a;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22776a.f75867b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c22776a.f75867b = 1;
            Object objM29460e = c23138f.m29460e(mediaRemoteMessageProtobuf, c22776a);
            return objM29460e == obj2 ? obj2 : objM29460e;
        }
        if (i11 == 1) {
            C8541r.m11034b(obj);
            return obj;
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        C4125s c4125s = new C4125s();
        c4125s.m6292m0(obj);
        return c4125s;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f5593a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17041P5) C17013L5.f54994b.get()).mo21015c());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20927h());
        }
    }

    @Override // p183Ic.InterfaceC2367l
    /* JADX INFO: renamed from: b */
    public EnumC2358c mo2929b(C2364i c2364i) {
        return EnumC2358c.SOURCE;
    }

    @Override // p183Ic.InterfaceC2359d
    /* JADX INFO: renamed from: c */
    public boolean mo1546c(Object obj, File file, C2364i c2364i) throws Throwable {
        try {
            C18268a.m24281d(((C7175c) ((InterfaceC3281v) obj).get()).f24437a.f24447a.f24449a.f5321d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("GifEncoder", 5);
            return false;
        }
    }
}
