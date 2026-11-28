package p135G5;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.settings2.model.AccountSettingsViewModel;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import la.C20292v0;
import p114F5.C1282d;
import p304Oa.C4431h;
import p304Oa.C4432i;
import p304Oa.C4438o;
import p389Sb.C5948S0;
import p477X.AbstractC7532U;
import p477X.C7535X;
import p567b9.AbstractC9903x;
import p740l0.C20101t;
import p803oi.InterfaceC21222a;
import p984z0.C25506A0;

/* JADX INFO: renamed from: G5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1550f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5071a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5072b;

    public /* synthetic */ C1550f(Object obj, int i10) {
        this.f5071a = i10;
        this.f5072b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        int iM9983l;
        boolean z10 = false;
        Class<?> clsM2242b = null;
        Object obj = this.f5072b;
        switch (this.f5071a) {
            case 0:
                C1551g c1551g = (C1551g) obj;
                C1282d c1282d = c1551g.f5074b;
                c1282d.getClass();
                try {
                    clsM2242b = c1282d.m2242b();
                    break;
                } catch (ClassNotFoundException unused) {
                }
                if (clsM2242b != null) {
                    Class<?> clsM2661b = c1551g.m2661b();
                    Method method = clsM2661b.getMethod("addWindowLayoutInfoListener", Activity.class, clsM2242b);
                    Method method2 = clsM2661b.getMethod("removeWindowLayoutInfoListener", clsM2242b);
                    C19981l.m26522d(method);
                    if (Modifier.isPublic(method.getModifiers())) {
                        C19981l.m26522d(method2);
                        if (Modifier.isPublic(method2.getModifiers())) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                return AccountSettingsViewModel.getSignedOutAccountPreference$lambda$19((AccountSettingsViewModel) obj);
            case 2:
                Context applicationContext = ((Application) obj).getApplicationContext();
                int i10 = C4438o.f15101a;
                SQLiteDatabase sQLiteDatabaseM6749a = new C4431h(applicationContext).m6749a();
                C4432i c4432iM6752c = C4438o.m6752c(sQLiteDatabaseM6749a.rawQuery("SELECT * FROM TVRATINGS WHERE countrycode='" + C4438o.m6757h(applicationContext).toUpperCase() + "'", null));
                c4432iM6752c.put(900, applicationContext.getString(R.string.show_settings_default_tv_shows));
                c4432iM6752c.put(0, applicationContext.getString(R.string.show_settings_dont_allow_tv_shows));
                sQLiteDatabaseM6749a.close();
                return c4432iM6752c;
            case 3:
                ((C5948S0) obj).m8362d();
                return Unit.f64582a;
            case 4:
                AbstractC7532U abstractC7532U = (AbstractC7532U) obj;
                if (abstractC7532U.f25580k.mo4864b()) {
                    C25506A0 c25506a0 = abstractC7532U.f25588s;
                    if (c25506a0.mo31950p() != -1) {
                        iM9983l = c25506a0.mo31950p();
                    } else if (Math.abs(abstractC7532U.m9984m()) >= Math.abs(Math.min(abstractC7532U.f25586q.mo6312A1(C7535X.f25607a), abstractC7532U.m9987p() / 2.0f) / abstractC7532U.m9987p())) {
                        iM9983l = ((Boolean) abstractC7532U.f25568H.getValue()).booleanValue() ? abstractC7532U.f25574e + 1 : abstractC7532U.f25574e;
                    } else {
                        iM9983l = abstractC7532U.m9983l();
                    }
                } else {
                    iM9983l = abstractC7532U.m9983l();
                }
                return Integer.valueOf(abstractC7532U.m9982k(iM9983l));
            case 5:
                int i11 = AbstractC9903x.f36123j;
                ((AbstractC9903x) obj).mo14187z1();
                return Unit.f64582a;
            case 6:
                ((PlaylistFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.action_more));
                return Unit.f64582a;
            case 7:
                Objects.toString((MediaEntity) obj);
                return Unit.f64582a;
            case 8:
                ((C20101t) obj).f64997Y.m28115h(true);
                return Boolean.TRUE;
            case 9:
                ((C20227d) obj).f65537l.invoke();
                return Unit.f64582a;
            default:
                InterfaceC21222a<Unit> interfaceC21222a = ((C20292v0) obj).f65839j;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
        }
    }
}
