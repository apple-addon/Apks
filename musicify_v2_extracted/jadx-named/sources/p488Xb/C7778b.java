package p488Xb;

import androidx.room.C9507z;
import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao_Impl;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1709B;
import p438V0.AbstractC6983b0;
import p438V0.InterfaceC6967M;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;
import p985z1.C25659Q;
import p985z1.C25688s;

/* JADX INFO: renamed from: Xb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7778b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26551a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26552b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f26553c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f26554d;

    public /* synthetic */ C7778b(Object obj, Object obj2, Object obj3, int i10) {
        this.f26551a = i10;
        this.f26552b = obj;
        this.f26553c = obj2;
        this.f26554d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f26551a) {
            case 0:
                C25659Q textResult = (C25659Q) obj;
                C19981l.m26525g(textResult, "textResult");
                boolean zM31973d = textResult.m31973d();
                String str = (String) this.f26552b;
                if (!zM31973d) {
                    return str;
                }
                C25688s c25688s = textResult.f88232b;
                int iM32038c = c25688s.m32038c(c25688s.f88320f - 1, true);
                int length = ((String) this.f26553c).length();
                String strM2886q0 = C1709B.m2886q0(iM32038c, (String) this.f26554d);
                String strM2886q1 = C1709B.m2886q0(iM32038c, str);
                return (strM2886q0.equals(strM2886q1) ? C1709B.m2886q0(Integer.max(1, iM32038c - length), str) : C1709B.m2886q0(Integer.max(1, (iM32038c - (length - (strM2886q0.length() - strM2886q1.length()))) - 1), str)).concat("…");
            case 1:
                return EmojiSubGroupDao_Impl.getSubGroups$lambda$7((String) this.f26552b, (C9507z) this.f26553c, (EmojiSubGroupDao_Impl) this.f26554d, (InterfaceC21050a) obj);
            default:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9354r(((Number) ((InterfaceC21222a) this.f26552b).invoke()).floatValue());
                graphicsLayer.mo9340F(((Number) ((InterfaceC21222a) this.f26553c).invoke()).floatValue());
                graphicsLayer.mo9342L((AbstractC6983b0) ((InterfaceC25623t0) this.f26554d).getValue());
                return Unit.f64582a;
        }
    }
}
