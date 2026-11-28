package com.apple.android.music.collection.mediaapi.viewmodel;

import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.H;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class UtilsKt {
    public static final String a(MediaEntity entity) {
        kotlin.jvm.internal.l.g(entity, "entity");
        if (entity.getPersistentId() != null) {
            return null;
        }
        String universalCloudLibraryId = entity.getUniversalCloudLibraryId();
        return (universalCloudLibraryId == null && (universalCloudLibraryId = entity.getCloudId()) == null) ? entity.getId() : universalCloudLibraryId;
    }

    public static final boolean b(String str) {
        return (str == null || Gj.A.Q(str) || !Uri.parse(str).getPathSegments().contains("personal-mix")) ? false : true;
    }

    public static final boolean c(String str) {
        return (str == null || Gj.A.Q(str) || !Uri.parse(str).getPathSegments().contains("personal-station")) ? false : true;
    }

    public static final String d(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            return str2;
        }
        if (str != null && !Gj.A.Q(str)) {
            Uri uri = Uri.parse(str);
            List<String> pathSegments = uri.getPathSegments();
            kotlin.jvm.internal.l.f(pathSegments, "getPathSegments(...)");
            str2 = (String) p042bi.v.l0(pathSegments);
            kotlin.jvm.internal.l.d(str2);
            if (!TextUtils.isDigitsOnly(str2) && Gj.A.F(str2, "id", false)) {
                str2 = Gj.A.g0(str2, "id");
            }
            if (!Gj.A.Q(str2) && !TextUtils.isDigitsOnly(str2)) {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames.contains("id")) {
                    return uri.getQueryParameter("id");
                }
                if (queryParameterNames.contains("ids")) {
                    return uri.getQueryParameter("ids");
                }
            }
        }
        return str2;
    }

    public static final MediatorLiveData e(H a10, H b10) {
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final F f10 = new F();
        final F f11 = new F();
        mediatorLiveData.addSource(a10, new UtilsKt$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.collection.mediaapi.viewmodel.A
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                f10.f62969a = obj;
                F f12 = f11;
                MediatorLiveData mediatorLiveData2 = mediatorLiveData;
                T t9 = f12.f62969a;
                if (obj != 0 && t9 != 0) {
                    mediatorLiveData2.setValue(new Pair(obj, t9));
                }
                return Unit.f62964a;
            }
        }));
        mediatorLiveData.addSource(b10, new UtilsKt$sam$androidx_lifecycle_Observer$0(new B(f11, f10, mediatorLiveData, 0)));
        return mediatorLiveData;
    }
}
