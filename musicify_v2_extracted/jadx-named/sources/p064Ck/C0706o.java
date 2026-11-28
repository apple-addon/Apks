package p064Ck;

import android.content.Context;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.android.music.library.model.LibrarySectionsSerializationUtils;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2137p;
import p214K1.C3077i;
import p295O1.C4293g;
import p558b0.C9716s;
import p660gk.C18812g;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ck.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0706o implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2384a;

    public /* synthetic */ C0706o(int i10) {
        this.f2384a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f2384a) {
            case 0:
                return Unit.f64582a;
            case 1:
                C2137p c2137p = (C2137p) obj;
                float f10 = c2137p.f6879a;
                return new C4293g((((long) Float.floatToRawIntBits(c2137p.f6880b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
            case 2:
                return new C9716s.a(((Context) obj).getContentResolver());
            case 3:
                return Long.valueOf(EmojiDao_Impl.size$lambda$4("SELECT COUNT(*) FROM emoji", (InterfaceC21050a) obj));
            case 4:
                return LibrarySectionsSerializationUtils.json$lambda$0((C18812g) obj);
            case 5:
                return ModalBottomSheetState._init_$lambda$0(obj);
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C3077i(((Integer) obj).intValue());
        }
    }
}
