package Ck;

import I.C1257p;
import android.content.Context;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.android.music.library.model.LibrarySectionsSerializationUtils;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import kotlin.Unit;
import p024b0.C3039s;

/* JADX INFO: renamed from: Ck.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1030o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2385a;

    public /* synthetic */ C1030o(int i10) {
        this.f2385a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f2385a) {
            case 0:
                return Unit.f62964a;
            case 1:
                C1257p c1257p = (C1257p) obj;
                float f10 = c1257p.f6814a;
                return new O1.g((((long) Float.floatToRawIntBits(c1257p.f6815b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
            case 2:
                return new C3039s.a(((Context) obj).getContentResolver());
            case 3:
                return Long.valueOf(EmojiDao_Impl.size$lambda$4("SELECT COUNT(*) FROM emoji", (p295o5.a) obj));
            case 4:
                return LibrarySectionsSerializationUtils.json$lambda$0((gk.g) obj);
            case 5:
                return ModalBottomSheetState._init_$lambda$0(obj);
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new K1.i(((Integer) obj).intValue());
        }
    }
}
