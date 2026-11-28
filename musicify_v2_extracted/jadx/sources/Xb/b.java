package Xb;

import Gj.B;
import V0.M;
import V0.b0;
import androidx.room.z;
import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;
import p507z1.C7030s;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26205d;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i10) {
        this.f26202a = i10;
        this.f26203b = obj;
        this.f26204c = obj2;
        this.f26205d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f26202a) {
            case 0:
                Q textResult = (Q) obj;
                kotlin.jvm.internal.l.g(textResult, "textResult");
                boolean zD = textResult.d();
                String str = (String) this.f26203b;
                if (!zD) {
                    return str;
                }
                C7030s c7030s = textResult.f86314b;
                int iC = c7030s.c(c7030s.f86402f - 1, true);
                int length = ((String) this.f26204c).length();
                String strQ0 = B.q0(iC, (String) this.f26205d);
                String strQ1 = B.q0(iC, str);
                return (strQ0.equals(strQ1) ? B.q0(Integer.max(1, iC - length), str) : B.q0(Integer.max(1, (iC - (length - (strQ0.length() - strQ1.length()))) - 1), str)).concat("…");
            case 1:
                return EmojiSubGroupDao_Impl.getSubGroups$lambda$7((String) this.f26203b, (z) this.f26204c, (EmojiSubGroupDao_Impl) this.f26205d, (p295o5.a) obj);
            default:
                M graphicsLayer = (M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.r(((Number) ((p308oi.a) this.f26203b).invoke()).floatValue());
                graphicsLayer.F(((Number) ((p308oi.a) this.f26204c).invoke()).floatValue());
                graphicsLayer.L((b0) ((InterfaceC7000t0) this.f26205d).getValue());
                return Unit.f62964a;
        }
    }
}
