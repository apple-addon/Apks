package com.apple.android.music.data.emoji.p584db.dao;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.privacy.SyncPrivacyTask;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20638m;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p853rc.C22953k;
import p926w6.C24320c;

/* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12327d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44204a;

    public /* synthetic */ C12327d(int i10) {
        this.f44204a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f44204a) {
            case 0:
                return EmojiSubGroupDao_Impl.resetAutoIncrementNumber$lambda$6("DELETE FROM sqlite_sequence WHERE name='emoji_sub_group'", (InterfaceC21050a) obj);
            case 1:
                return SyncPrivacyTask.sync$lambda$1((MediaAccountAdaptor) obj);
            case 2:
                return WebContainerScripts.getScriptsAsHTMLTags$lambda$4((String) obj);
            case 3:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT id FROM cachedaudioanalysis WHERE hasFades != 1");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        arrayList.add(interfaceC21052cMo24558J0.mo13849y0(0));
                    }
                    interfaceC21052cMo24558J0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            case 4:
                return Unit.f64582a;
            default:
                C24320c c24320c = (C24320c) obj;
                C22953k c22953k = C22953k.f76661c;
                c22953k.getClass();
                Objects.toString(c24320c);
                if ((c24320c != null ? c24320c.f82168a : null) == C24320c.a.ENTITY_CHANGE_EVENT) {
                    AbstractC20638m.m27198g(c22953k, null, null, 7);
                } else {
                    if ((c24320c != null ? c24320c.f82168a : null) == C24320c.a.REVISION_NUMBER_UPDATE) {
                        AbstractC20638m.m27198g(c22953k, null, null, 7);
                    }
                }
                return Unit.f64582a;
        }
    }
}
