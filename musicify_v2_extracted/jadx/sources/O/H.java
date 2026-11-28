package O;

import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.room.viewmodel.IdRoomViewModel;
import java.lang.reflect.Method;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13752a;

    public /* synthetic */ H(int i10) {
        this.f13752a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f13752a) {
            case 0:
                float f10 = S.f13850a;
                return Boolean.TRUE;
            case 1:
                Rb.n.a("LocalGridSize");
                throw null;
            case 2:
                return Unit.f62964a;
            case 3:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return "Requesting Google Play Age Signals access failed";
            case 4:
                return C4.f.h(null);
            case 5:
                p506z0.T t9 = p172i0.j.f59406a;
                return null;
            case 6:
                return new p268mh.W(3);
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
