package p102Ee;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.google.android.gms.common.api.Status;
import ke.AbstractC19925f;
import ke.C19920a;
import ke.C19921b;
import ne.C20856m;
import p490Xd.C7826s;

/* JADX INFO: renamed from: Ee.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1080l extends AbstractC19925f {

    /* JADX INFO: renamed from: m */
    public static final C19920a f3384m = new C19920a("Auth.Api.Identity.SignIn.API", new C1076h(), new C19920a.g());

    /* JADX INFO: renamed from: l */
    public final String f3385l;

    public C1080l(Activity activity, C7826s c7826s) {
        super(activity, activity, f3384m, c7826s, AbstractC19925f.a.f64494c);
        this.f3385l = C1083o.m1797a();
    }

    /* JADX INFO: renamed from: e */
    public final String m1794e(Intent intent) throws C19921b {
        Status statusCreateFromParcel;
        if (intent == null) {
            throw new C19921b(Status.f54258g);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra(EmojiClass.COLUMN_EMOJI_STATUS);
        if (byteArrayExtra == null) {
            statusCreateFromParcel = null;
        } else {
            C20856m.m27427h(creator);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
            parcelObtain.setDataPosition(0);
            statusCreateFromParcel = creator.createFromParcel(parcelObtain);
            parcelObtain.recycle();
        }
        Status status = statusCreateFromParcel;
        if (status == null) {
            throw new C19921b(Status.f54260j);
        }
        if (!status.m20342a0()) {
            throw new C19921b(status);
        }
        String stringExtra = intent.getStringExtra("phone_number_hint_result");
        if (stringExtra != null) {
            return stringExtra;
        }
        throw new C19921b(Status.f54258g);
    }

    public C1080l(Context context, C7826s c7826s) {
        super(context, null, f3384m, c7826s, AbstractC19925f.a.f64494c);
        this.f3385l = C1083o.m1797a();
    }
}
