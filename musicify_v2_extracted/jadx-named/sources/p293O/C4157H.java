package p293O;

import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.room.viewmodel.IdRoomViewModel;
import java.lang.reflect.Method;
import kotlin.Unit;
import mh.C20681W;
import p048C4.C0558f;
import p368Rb.C5068n;
import p682i0.C19038j;
import p803oi.InterfaceC21222a;
import p984z0.C25551T;

/* JADX INFO: renamed from: O.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4157H implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13927a;

    public /* synthetic */ C4157H(int i10) {
        this.f13927a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f13927a) {
            case 0:
                float f10 = C4178S.f14026a;
                return Boolean.TRUE;
            case 1:
                C5068n.m7361a("LocalGridSize");
                throw null;
            case 2:
                return Unit.f64582a;
            case 3:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return "Requesting Google Play Age Signals access failed";
            case 4:
                return C0558f.m1093h(null);
            case 5:
                C25551T c25551t = C19038j.f60968a;
                return null;
            case 6:
                return new C20681W(3);
            case 7:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", new Class[0]);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            default:
                return IdRoomViewModel.mSeeAllResult_delegate$lambda$0();
        }
    }
}
