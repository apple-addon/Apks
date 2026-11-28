package com.apple.android.music.data.emoji.db.dao;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.privacy.SyncPrivacyTask;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import p263mc.AbstractC5494m;
import p308oi.l;
import p362rc.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42994a;

    public /* synthetic */ d(int i10) {
        this.f42994a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f42994a) {
            case 0:
                return EmojiSubGroupDao_Impl.resetAutoIncrementNumber$lambda$6("DELETE FROM sqlite_sequence WHERE name='emoji_sub_group'", (p295o5.a) obj);
            case 1:
                return SyncPrivacyTask.sync$lambda$1((MediaAccountAdaptor) obj);
            case 2:
                return WebContainerScripts.getScriptsAsHTMLTags$lambda$4((String) obj);
            case 3:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT id FROM cachedaudioanalysis WHERE hasFades != 1");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        arrayList.add(cVarJ0.y0(0));
                    }
                    cVarJ0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            case 4:
                return Unit.f62964a;
            default:
                p452w6.c cVar = (p452w6.c) obj;
                k kVar = k.f74939c;
                kVar.getClass();
                Objects.toString(cVar);
                if ((cVar != null ? cVar.f80338a : null) == w6.c.a.ENTITY_CHANGE_EVENT) {
                    AbstractC5494m.g(kVar, null, null, 7);
                } else {
                    if ((cVar != null ? cVar.f80338a : null) == w6.c.a.REVISION_NUMBER_UPDATE) {
                        AbstractC5494m.g(kVar, null, null, 7);
                    }
                }
                return Unit.f62964a;
        }
    }
}
