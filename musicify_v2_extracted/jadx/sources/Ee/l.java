package Ee;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.google.android.gms.common.api.Status;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends p227ke.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p227ke.a f3377m = new p227ke.a("Auth.Api.Identity.SignIn.API", new h(), new ke.a.g());
    public final String l;

    public l(Activity activity, Xd.s sVar) {
        super(activity, activity, f3377m, sVar, ke.f.a.f62878c);
        this.l = o.a();
    }

    public final String e(Intent intent) throws p227ke.b {
        Status statusCreateFromParcel;
        if (intent == null) {
            throw new p227ke.b(Status.f52824g);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra(EmojiClass.COLUMN_EMOJI_STATUS);
        if (byteArrayExtra == null) {
            statusCreateFromParcel = null;
        } else {
            C5538m.h(creator);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
            parcelObtain.setDataPosition(0);
            statusCreateFromParcel = creator.createFromParcel(parcelObtain);
            parcelObtain.recycle();
        }
        Status status = statusCreateFromParcel;
        if (status == null) {
            throw new p227ke.b(Status.f52826j);
        }
        if (!status.a0()) {
            throw new p227ke.b(status);
        }
        String stringExtra = intent.getStringExtra("phone_number_hint_result");
        if (stringExtra != null) {
            return stringExtra;
        }
        throw new p227ke.b(Status.f52824g);
    }

    public l(Context context, Xd.s sVar) {
        super(context, null, f3377m, sVar, ke.f.a.f62878c);
        this.l = o.a();
    }
}
