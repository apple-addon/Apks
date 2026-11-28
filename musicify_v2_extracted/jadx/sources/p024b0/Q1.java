package p024b0;

import android.view.View;
import android.view.ViewGroup;
import androidx.room.z;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.android.music.player.viewmodel.EmojiBar;
import kotlin.Unit;
import kotlin.jvm.internal.B;
import p295o5.a;
import p308oi.l;
import p338q8.AbstractC6140u3;
import p506z0.A0;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.L;
import p507z1.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34352d;

    public /* synthetic */ Q1(Object obj, Object obj2, Object obj3, int i10) {
        this.f34349a = i10;
        this.f34350b = obj;
        this.f34351c = obj2;
        this.f34352d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        S sB;
        S sB2;
        S sB3;
        switch (this.f34349a) {
            case 0:
                C3009h1 c3009h1 = (C3009h1) obj;
                C7015c.d dVar = (C7015c.d) this.f34351c;
                T t9 = dVar.f86357a;
                S sB4 = ((AbstractC7027o) t9).b();
                L lC = null;
                L l = sB4 != null ? sB4.f86319a : null;
                A0 a10 = ((W0) this.f34352d).f34426b;
                L lC2 = (!((a10.p() & 1) != 0) || (sB3 = ((AbstractC7027o) t9).b()) == null) ? null : sB3.f86320b;
                ((T1) this.f34350b).getClass();
                if (l != null) {
                    lC2 = l.c(lC2);
                }
                L lC3 = ((a10.p() & 2) == 0 || (sB2 = ((AbstractC7027o) t9).b()) == null) ? null : sB2.f86321c;
                if (lC2 != null) {
                    lC3 = lC2.c(lC3);
                }
                if ((a10.p() & 4) != 0 && (sB = ((AbstractC7027o) t9).b()) != null) {
                    lC = sB.f86322d;
                }
                if (lC3 != null) {
                    lC = lC3.c(lC);
                }
                c3009h1.getClass();
                c3009h1.f34526b = c3009h1.f34525a.c(new C3006g1(new B(), dVar, lC, 0));
                return Unit.f62964a;
            case 1:
                String str = (String) obj;
                EmojiKeyboardViewModel emojiKeyboardViewModelD1 = ((EmojiKeyboard) this.f34350b).d1();
                kotlin.jvm.internal.l.d(str);
                emojiKeyboardViewModelD1.updateEmojiKeySelected(str);
                View view = ((AbstractC6140u3) this.f34351c).f30564d;
                kotlin.jvm.internal.l.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).removeView((EmojiBar) this.f34352d);
                return Unit.f62964a;
            default:
                return EmojiDao_Impl.getEmojis$lambda$10((String) this.f34350b, (z) this.f34351c, (EmojiDao_Impl) this.f34352d, (a) obj);
        }
    }
}
