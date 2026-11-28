package p558b0;

import android.view.View;
import android.view.ViewGroup;
import androidx.room.C9507z;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.android.music.player.viewmodel.EmojiBar;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22665u3;
import p984z0.C25506A0;
import p985z1.AbstractC25684o;
import p985z1.C25654L;
import p985z1.C25660S;
import p985z1.C25672c;

/* JADX INFO: renamed from: b0.Q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9631Q1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34876a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34877b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34878c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f34879d;

    public /* synthetic */ C9631Q1(Object obj, Object obj2, Object obj3, int i10) {
        this.f34876a = i10;
        this.f34877b = obj;
        this.f34878c = obj2;
        this.f34879d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C25660S c25660sMo32033b;
        C25660S c25660sMo32033b2;
        C25660S c25660sMo32033b3;
        switch (this.f34876a) {
            case 0:
                C9685h1 c9685h1 = (C9685h1) obj;
                C25672c.d dVar = (C25672c.d) this.f34878c;
                T t9 = dVar.f88275a;
                C25660S c25660sMo32033b4 = ((AbstractC25684o) t9).mo32033b();
                C25654L c25654lM31966c = null;
                C25654L c25654l = c25660sMo32033b4 != null ? c25660sMo32033b4.f88237a : null;
                C25506A0 c25506a0 = ((C9647W0) this.f34879d).f34955b;
                C25654L c25654lM31966c2 = (!((c25506a0.mo31950p() & 1) != 0) || (c25660sMo32033b3 = ((AbstractC25684o) t9).mo32033b()) == null) ? null : c25660sMo32033b3.f88238b;
                ((C9639T1) this.f34877b).getClass();
                if (c25654l != null) {
                    c25654lM31966c2 = c25654l.m31966c(c25654lM31966c2);
                }
                C25654L c25654lM31966c3 = ((c25506a0.mo31950p() & 2) == 0 || (c25660sMo32033b2 = ((AbstractC25684o) t9).mo32033b()) == null) ? null : c25660sMo32033b2.f88239c;
                if (c25654lM31966c2 != null) {
                    c25654lM31966c3 = c25654lM31966c2.m31966c(c25654lM31966c3);
                }
                if ((c25506a0.mo31950p() & 4) != 0 && (c25660sMo32033b = ((AbstractC25684o) t9).mo32033b()) != null) {
                    c25654lM31966c = c25660sMo32033b.f88240d;
                }
                if (c25654lM31966c3 != null) {
                    c25654lM31966c = c25654lM31966c3.m31966c(c25654lM31966c);
                }
                c9685h1.getClass();
                c9685h1.f35055b = c9685h1.f35054a.m32014c(new C9682g1(new C19960B(), dVar, c25654lM31966c, 0));
                return Unit.f64582a;
            case 1:
                String str = (String) obj;
                EmojiKeyboardViewModel emojiKeyboardViewModelM16126d1 = ((EmojiKeyboard) this.f34877b).m16126d1();
                C19981l.m26522d(str);
                emojiKeyboardViewModelM16126d1.updateEmojiKeySelected(str);
                View view = ((AbstractC22665u3) this.f34878c).f31017d;
                C19981l.m26523e(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).removeView((EmojiBar) this.f34879d);
                return Unit.f64582a;
            default:
                return EmojiDao_Impl.getEmojis$lambda$10((String) this.f34877b, (C9507z) this.f34878c, (EmojiDao_Impl) this.f34879d, (InterfaceC21050a) obj);
        }
    }
}
