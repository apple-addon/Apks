package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b$\b\u0017\u0018\u0000 Ç\u00012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006:\u0004È\u0001É\u0001B/\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010 \u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0004¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b.\u0010-J\u0017\u00101\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u0004\u0018\u00010/¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u00032\b\u0010:\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b;\u0010<J1\u0010=\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b=\u0010!J\u0019\u0010>\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bC\u0010?J\u0017\u0010D\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bF\u0010?J\u0017\u0010G\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bG\u0010HJA\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0018H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u0018H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u000bH\u0002¢\u0006\u0004\bU\u0010VJ3\u0010W\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bW\u0010!J\u001f\u0010[\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020\u0005H\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00142\u0006\u0010]\u001a\u00020XH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u00142\u0006\u0010]\u001a\u00020XH\u0002¢\u0006\u0004\b`\u0010_J\u0017\u0010a\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0005H\u0002¢\u0006\u0004\ba\u0010bJ9\u0010f\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00182\u0006\u0010d\u001a\u0002062\b\b\u0002\u0010e\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bf\u0010gJ\u001f\u0010i\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010h\u001a\u00020\u000bH\u0002¢\u0006\u0004\bi\u0010jJI\u0010l\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bl\u0010mJC\u0010n\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\b\u0002\u0010e\u001a\u00020\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bn\u0010MJ\u001b\u0010q\u001a\u0004\u0018\u00010\u00052\b\u0010p\u001a\u0004\u0018\u00010oH\u0002¢\u0006\u0004\bq\u0010rJ7\u0010s\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bs\u0010tJ7\u0010u\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bu\u0010tJ7\u0010v\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bv\u0010tJ7\u0010w\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bw\u0010tJ\u001f\u0010x\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0002H\u0002¢\u0006\u0004\bx\u0010BJA\u0010{\u001a\u00020\u00142\u0006\u0010y\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020X2\u0006\u0010:\u001a\u00020\u00022\u0006\u0010z\u001a\u00020\u000b2\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b{\u0010|J \u0010\u007f\u001a\u00020\u00142\u0006\u0010}\u001a\u00020\u00022\u0006\u0010~\u001a\u00020\u0003H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020\u00032\u0006\u0010}\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u0081\u0001\u0010<J,\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030\u0083\u0001\u0018\u00010\u0082\u00012\b\u0010J\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0015\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J4\u0010\u0089\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0082\u00012\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010z\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001d\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\b\b\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\n\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R&\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\f\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010V\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001f\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\b\u000e\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0093\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0093\u0001R\u001f\u0010\u009c\u0001\u001a\u0002068\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010§\u0001\u001a\u00030¦\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R \u0010\u00ad\u0001\u001a\u00020'8DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R(\u0010®\u0001\u001a\u00020\u00028\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0005\b²\u0001\u0010ER/\u0010\u0012\u001a\u00020\u00032\u0007\u0010³\u0001\u001a\u00020\u00038\u0004@DX\u0084\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010´\u0001\u001a\u0005\b\u0012\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u0013\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R*\u0010½\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b½\u0001\u0010£\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0005\bÀ\u0001\u0010?R\u0017\u0010Á\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010\u0093\u0001R\u0017\u0010Â\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010\u0093\u0001R(\u0010Ã\u0001\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÃ\u0001\u0010\u0093\u0001\u001a\u0005\bÄ\u0001\u0010V\"\u0006\bÅ\u0001\u0010\u0096\u0001R\u0019\u0010Æ\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010´\u0001¨\u0006Ê\u0001"}, d2 = {"Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "Lcom/airbnb/epoxy/Typed3EpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "", "", "Lcom/apple/android/music/profiles/X;", "Landroid/content/Context;", "ctx", "LJ9/a;", "editSession", "", "numOfFragmentsToPop", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "<init>", "(Landroid/content/Context;LJ9/a;ILcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V", "data", "isAddMusicMode", "selectedItemIds", "", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V", "key", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationship", "shelfIndex", "populateViews", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V", "addAboutSection", "()V", "titleToOverride", "configureHeaderImpressions", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V", "configureAboutImpression", "id", "onOptionSelectedToolbar", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V", "context", "Lcom/apple/android/music/common/t0;", "getViewController", "(Landroid/content/Context;)Lcom/apple/android/music/common/t0;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "LN8/d;", "metricImpressionLogger", "setImpressionLogger", "(LN8/d;)V", "getImpressionLogger", "()LN8/d;", "targetViewId", "", "percentage", "onTitleScrolled", "(IF)V", "entity", "isActionbarOverlay", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "onConfigureHeaderImpressions", "onLogItemDurationOnScreenById", "(Ljava/lang/String;)V", "relationshipKey", "onConfigureImpressions", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onAddToCurrentlyVisibleIds", "onLogItemDurationOnScreen", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onRemoveFromCurrentlyVisibleIds", "getConcertItemsToDisplay", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "itemIndex", "relationshipTitle", "Lcom/airbnb/epoxy/w;", "addConcertModel", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)Lcom/airbnb/epoxy/w;", "showViewHeader", "(Ljava/lang/String;)Z", "relationships", "isChevronVisible", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z", "hasMoreConcertsThanDisplayLimit", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z", "getMaxConcertDisplayCount", "()I", "addViewHeader", "Landroid/view/View;", "view", "roomUrl", "onConcertHeaderClicked", "(Landroid/view/View;Ljava/lang/String;)V", "v", "adjustForSimilarArtistHeader", "(Landroid/view/View;)V", "undoSimilarArtistHeaderAdjustments", "bottomPadding", "(Ljava/lang/String;)I", "relationshipValue", "numViewsToShowOnScreen", "numRows", "addAbsolutePeekCarousel", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V", "endSpacing", "getPeek", "(Ljava/lang/String;I)I", "index", "addSwipingChartItemA2", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;IILjava/lang/String;I)Lcom/airbnb/epoxy/w;", "addLargeListD3BindingModel", "", "durationInMilliseconds", "getVideoDuration", "(Ljava/lang/Long;)Ljava/lang/String;", "addStackedGridFVideoBindingModel", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;", "addSwipingGridACatalogOnlyModel", "addSwipingGridBBindingModel", "addFeatureBindingModel", "configureImpressions", "relationShipKey", "position", "setOnClickListeners", "(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V", "item", "isAdded", "addItemToEditSession", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", "isItemInEditSession", "", "", "getActionDetails", "(Ljava/lang/String;)Ljava/util/Map;", "LZ6/f;", "getTopSongsDataSource", "()LZ6/f;", "getParentLocationMetrics", "(Ljava/lang/String;I)Ljava/util/Map;", "Landroid/content/Context;", "getCtx", "()Landroid/content/Context;", "LJ9/a;", "getEditSession", "()LJ9/a;", "setEditSession", "(LJ9/a;)V", "I", "getNumOfFragmentsToPop", "setNumOfFragmentsToPop", "(I)V", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "getControllerCallbacks", "()Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "numberOfColumnWideForAboutSection", "standardSwooshItemCountOnScreen", "widthRatio", "F", "getWidthRatio", "()F", "latestReleaseRelationship", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "latestReleaseKey", "Ljava/lang/String;", "impressionLogger", "LN8/d;", "Ljava/text/Format;", "RELEASE_YEAR_FORMAT", "Ljava/text/Format;", "profilePageViewController$delegate", "Lai/k;", "getProfilePageViewController", "()Lcom/apple/android/music/common/t0;", "profilePageViewController", "currentData", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getCurrentData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setCurrentData", "value", "Z", "()Z", "setAddMusicMode", "(Z)V", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "setSelectedItemIds", "(Ljava/util/Set;)V", "recommendationId", "getRecommendationId", "()Ljava/lang/String;", "setRecommendationId", "itemSpacing", "peek", "firstConcertShelfEpoxyIndex", "getFirstConcertShelfEpoxyIndex", "setFirstConcertShelfEpoxyIndex", "firstConcertShelfIsReached", "Companion", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseProfileEpoxyController extends com.airbnb.epoxy.Typed3EpoxyController<com.apple.android.music.mediaapi.models.MediaEntity, java.lang.Boolean, java.util.Set<java.lang.String>> implements com.apple.android.music.profiles.X {
    public static final int $stable = 8;
    public static final java.lang.String ABOUT_SECTION_IMPRESSION_METRIC_ID = "notes";
    public static final java.lang.String ALL_UPCOMING_CONCERTS = "all-upcoming-concerts";
    public static final java.lang.String APPEARS_ON_ALBUMS = "appears-on-albums";
    public static final int ARTISTS_TOP_SONGS_VIEW_LIMIT = 24;
    public static final java.lang.String COMPILATION_ALBUMS = "compilation-albums";
    public static final com.apple.android.music.profiles.BaseProfileEpoxyController.a Companion = null;
    public static final java.lang.String FEATURED_ALBUMS = "featured-albums";
    public static final java.lang.String FEATURED_PLAYLISTS = "featured-playlists";
    public static final java.lang.String FEATURED_RELEASE = "featured-release";
    public static final java.lang.String FULL_ALBUMS = "full-albums";
    public static final java.lang.String LATEST_RELEASE = "latest-release";
    public static final java.lang.String LIVE_ALBUMS = "live-albums";
    public static final java.lang.String MORE_TO_HEAR = "more-to-hear";
    public static final java.lang.String MORE_TO_SEE = "more-to-see";
    public static final java.lang.String MUSIC_VIDEOS = "music-videos";
    public static final java.lang.String NEARBY_UPCOMING_CONCERTS = "nearby-upcoming-concerts";
    public static final int PHONE_LAYOUT_CONCERTS_PER_ROW = 5;
    public static final java.lang.String PLAYLISTS = "playlists";
    private static final int PLAYLIST_FLOW_TRACK_SWOOSH_COLUMNS_ON_SCREEN = 1;
    public static final java.lang.String RADIO_SHOWS = "radio-shows";
    public static final java.lang.String RL_LATEST_RELEASES = "latest-releases";
    public static final java.lang.String RL_TOP_RELEASES = "top-releases";
    public static final java.lang.String SIMILAR_ARTISTS = "similar-artists";
    public static final java.lang.String SINGLES = "singles";
    public static final int TABLET_LAYOUT_CONCERTS_PER_ROW = 4;
    private static final java.lang.String TAG = "BaseProfileEpoxyController";
    public static final java.lang.String TOP_MUSIC_VIDEOS = "top-music-videos";
    public static final java.lang.String TOP_SONGS = "top-songs";
    private final java.text.Format RELEASE_YEAR_FORMAT;
    private final com.apple.android.music.profiles.BaseProfileEpoxyController.b controllerCallbacks;
    private final android.content.Context ctx;
    protected com.apple.android.music.mediaapi.models.MediaEntity currentData;
    private J9.a editSession;
    private int firstConcertShelfEpoxyIndex;
    private boolean firstConcertShelfIsReached;
    private N8.d impressionLogger;
    private boolean isAddMusicMode;
    private final int itemSpacing;
    private java.lang.String latestReleaseKey;
    private com.apple.android.music.mediaapi.models.internals.Relationship latestReleaseRelationship;
    private int numOfFragmentsToPop;
    private final int numberOfColumnWideForAboutSection;
    private final int peek;
    private final p020ai.k profilePageViewController$delegate;
    private java.lang.String recommendationId;
    private java.util.Set<java.lang.String> selectedItemIds;
    private int standardSwooshItemCountOnScreen;
    private final float widthRatio;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void A(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends kotlin.jvm.internal.C5267k implements p308oi.t<java.lang.String, android.view.View, com.apple.android.music.mediaapi.models.MediaEntity, java.lang.Integer, java.lang.String, java.lang.Integer, kotlin.Unit> {
        public final java.lang.Object g(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
                r1 = this;
                java.lang.String r2 = (java.lang.String) r2
                android.view.View r3 = (android.view.View) r3
                com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "p1"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "p2"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.Object r1 = r1.receiver
                com.apple.android.music.profiles.BaseProfileEpoxyController r1 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r1
                com.apple.android.music.profiles.BaseProfileEpoxyController.access$setOnClickListeners(r1, r2, r3, r4, r5, r6, r7)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    static {
            com.apple.android.music.profiles.BaseProfileEpoxyController$a r0 = new com.apple.android.music.profiles.BaseProfileEpoxyController$a
            r0.<init>()
            com.apple.android.music.profiles.BaseProfileEpoxyController.Companion = r0
            return
    }

    public BaseProfileEpoxyController(android.content.Context r2, J9.a r3, int r4, com.apple.android.music.profiles.BaseProfileEpoxyController.b r5) {
            r1 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.ctx = r2
            r1.editSession = r3
            r1.numOfFragmentsToPop = r4
            r1.controllerCallbacks = r5
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131427437(0x7f0b006d, float:1.847649E38)
            int r3 = r3.getInteger(r4)
            r1.numberOfColumnWideForAboutSection = r3
            android.content.res.Resources r4 = r2.getResources()
            r5 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r4 = r4.getInteger(r5)
            r1.standardSwooshItemCountOnScreen = r4
            float r3 = (float) r3
            float r4 = (float) r4
            float r3 = r3 / r4
            r1.widthRatio = r3
            android.content.res.Resources r3 = r2.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            android.os.LocaleList r3 = r3.getLocales()
            r2.f r4 = new r2.f
            r4 = 0
            java.util.Locale r3 = r3.get(r4)
            r4 = 1
            java.text.DateFormat r3 = java.text.DateFormat.getDateInstance(r4, r3)
            java.lang.String r4 = "getDateInstance(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r1.RELEASE_YEAR_FORMAT = r3
            Ba.P r3 = new Ba.P
            r4 = 5
            r3.<init>(r1, r4)
            ai.t r3 = p020ai.l.b(r3)
            r1.profilePageViewController$delegate = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r1.selectedItemIds = r3
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131165485(0x7f07012d, float:1.7945188E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r1.itemSpacing = r3
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165486(0x7f07012e, float:1.794519E38)
            int r2 = r2.getDimensionPixelSize(r3)
            r1.peek = r2
            return
    }

    public /* synthetic */ BaseProfileEpoxyController(android.content.Context r1, J9.a r2, int r3, com.apple.android.music.profiles.BaseProfileEpoxyController.b r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r0 = this;
            r6 = r5 & 2
            if (r6 == 0) goto L5
            r2 = 0
        L5:
            r5 = r5 & 4
            if (r5 == 0) goto La
            r3 = 0
        La:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void A(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, int r4, com.apple.android.music.A1 r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            addLargeListD3BindingModel$lambda$28(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ boolean B(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, int r2, com.apple.android.music.mediaapi.models.MediaEntity r3, int r4, android.view.View r5) {
            boolean r0 = setOnClickListeners$lambda$49(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ void C(com.apple.android.music.profiles.BaseProfileEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, android.widget.CompoundButton r2, boolean r3) {
            addSwipingChartItemA2$lambda$23$lambda$22$lambda$21(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.v1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            addSwipingGridACatalogOnlyModel$lambda$40(r0, r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ void access$setOnClickListeners(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, android.view.View r2, com.apple.android.music.mediaapi.models.MediaEntity r3, int r4, java.lang.String r5, int r6) {
            r0.setOnClickListeners(r1, r2, r3, r4, r5, r6)
            return
    }

    private final void addAbsolutePeekCarousel(java.lang.String r21, com.apple.android.music.mediaapi.models.internals.Relationship r22, float r23, int r24, int r25) {
            r20 = this;
            r0 = r20
            r1 = r21
            r5 = r25
            r2 = 0
            boolean r3 = r0.firstConcertShelfIsReached
            r8 = 1
            if (r3 != 0) goto L11
            int r3 = r0.firstConcertShelfEpoxyIndex
            int r3 = r3 + r8
            r0.firstConcertShelfEpoxyIndex = r3
        L11:
            java.lang.String r9 = "nearby-upcoming-concerts"
            boolean r3 = kotlin.jvm.internal.l.c(r1, r9)
            java.lang.String r10 = "all-upcoming-concerts"
            if (r3 != 0) goto L21
            boolean r3 = kotlin.jvm.internal.l.c(r1, r10)
            if (r3 == 0) goto L23
        L21:
            r0.firstConcertShelfIsReached = r8
        L23:
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r22.getEntities()
            if (r11 == 0) goto L297
            int r3 = r11.length
            if (r3 != 0) goto L2e
            goto L297
        L2e:
            c8.a r12 = new c8.a
            r12.<init>()
            java.lang.CharSequence[] r3 = new java.lang.CharSequence[r8]
            r3[r2] = r1
            java.lang.String r4 = "abs"
            r12.q(r4, r3)
            r12.E(r1)
            D9.m r3 = new D9.m
            r3.<init>(r1, r0)
            r12.H(r3)
            J3.h r3 = new J3.h
            r3.<init>()
            r12.I(r3)
            android.content.Context r3 = r0.ctx
            android.content.res.Resources r3 = r3.getResources()
            boolean r4 = r0.isAddMusicMode
            if (r4 == 0) goto L5d
            r4 = 2131166503(0x7f070527, float:1.7947253E38)
            goto L60
        L5d:
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
        L60:
            int r3 = r3.getDimensionPixelSize(r4)
            java.lang.String r7 = "top-songs"
            boolean r4 = kotlin.jvm.internal.l.c(r1, r7)
            if (r4 != 0) goto L7d
            boolean r4 = kotlin.jvm.internal.l.c(r1, r9)
            if (r4 != 0) goto L7d
            boolean r4 = kotlin.jvm.internal.l.c(r1, r10)
            if (r4 != 0) goto L7d
            int r4 = r0.itemSpacing
            r18 = r4
            goto L7f
        L7d:
            r18 = r2
        L7f:
            java.lang.String r6 = "latest-release"
            boolean r4 = kotlin.jvm.internal.l.c(r1, r6)
            java.lang.String r13 = "featured-release"
            if (r4 != 0) goto L9f
            boolean r4 = kotlin.jvm.internal.l.c(r1, r13)
            if (r4 == 0) goto L90
            goto L9f
        L90:
            android.content.Context r4 = r0.ctx
            android.content.res.Resources r4 = r4.getResources()
            r14 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r4 = r4.getDimensionPixelSize(r14)
        L9d:
            r15 = r4
            goto Lad
        L9f:
            android.content.Context r4 = r0.ctx
            android.content.res.Resources r4 = r4.getResources()
            r14 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r4 = r4.getDimensionPixelSize(r14)
            goto L9d
        Lad:
            int r4 = r1.hashCode()
            r14 = -1653939864(0xffffffff9d6ae168, float:-3.1086174E-21)
            if (r4 == r14) goto Lcf
            r14 = -1313771642(0xffffffffb1b16f86, float:-5.1640567E-9)
            if (r4 == r14) goto Lc8
            r14 = 1401299905(0x538623c1, float:1.152251E12)
            if (r4 == r14) goto Lc1
            goto Ld5
        Lc1:
            boolean r4 = r1.equals(r6)
            if (r4 == 0) goto Ld5
            goto Ld7
        Lc8:
            boolean r4 = r1.equals(r7)
            if (r4 != 0) goto Ld7
            goto Ld5
        Lcf:
            boolean r4 = r1.equals(r13)
            if (r4 != 0) goto Ld7
        Ld5:
            r14 = r3
            goto Le7
        Ld7:
            android.content.Context r4 = r0.ctx
            android.content.res.Resources r4 = r4.getResources()
            r14 = 2131165588(0x7f070194, float:1.7945397E38)
            int r4 = r4.getDimensionPixelSize(r14)
            int r4 = r3 - r4
            r14 = r4
        Le7:
            int r4 = r0.getPeek(r1, r3)
            r12.L(r4)
            r4 = r13
            com.airbnb.epoxy.Carousel$b r13 = new com.airbnb.epoxy.Carousel$b
            int r17 = r20.bottomPadding(r21)
            r16 = r3
            r13.<init>(r14, r15, r16, r17, r18)
            r12.K(r13)
            r13 = r24
            r12.D(r13)
            r3 = r23
            r12.G(r3)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            int r15 = r11.length
            r3 = r2
        L10e:
            if (r2 >= r15) goto L291
            r16 = r2
            r2 = r11[r16]
            int r17 = r3 + 1
            int r18 = r1.hashCode()
            switch(r18) {
                case -1865828127: goto L259;
                case -1653939864: goto L23e;
                case -1503697309: goto L228;
                case -1494907708: goto L21b;
                case -1313771642: goto L1f9;
                case -1252115376: goto L1dc;
                case -621458748: goto L1ca;
                case -218577166: goto L1bf;
                case 308521336: goto L1af;
                case 352733998: goto L19c;
                case 410890120: goto L193;
                case 490624210: goto L18a;
                case 672642048: goto L181;
                case 832546307: goto L178;
                case 887466026: goto L16f;
                case 1310418917: goto L166;
                case 1353476322: goto L15d;
                case 1401299905: goto L150;
                case 1814380409: goto L137;
                case 2041224706: goto L12e;
                case 2094531883: goto L125;
                default: goto L11d;
            }
        L11d:
            r13 = r6
            r18 = r7
            r19 = r8
            r8 = r4
            goto L267
        L125:
            java.lang.String r3 = "singles"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1a6
            goto L11d
        L12e:
            java.lang.String r3 = "featured-playlists"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1a6
            goto L11d
        L137:
            java.lang.String r3 = "more-to-see"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L140
            goto L11d
        L140:
            java.lang.String r3 = r22.getTitle()
            com.airbnb.epoxy.w r2 = r0.addStackedGridFVideoBindingModel(r1, r2, r3, r5)
        L148:
            r13 = r6
            r18 = r7
            r19 = r8
            r8 = r4
            goto L27e
        L150:
            boolean r3 = r1.equals(r6)
            if (r3 != 0) goto L157
            goto L11d
        L157:
            r13 = r6
            r19 = r8
            r8 = r4
            goto L249
        L15d:
            java.lang.String r3 = "full-albums"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1a6
            goto L11d
        L166:
            java.lang.String r3 = "live-albums"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1a6
            goto L11d
        L16f:
            java.lang.String r3 = "similar-artists"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1a6
            goto L11d
        L178:
            java.lang.String r3 = "appears-on-albums"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1a6
            goto L11d
        L181:
            java.lang.String r3 = "music-videos"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1a6
            goto L11d
        L18a:
            java.lang.String r3 = "latest-releases"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L157
            goto L11d
        L193:
            java.lang.String r3 = "more-to-hear"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1a6
            goto L11d
        L19c:
            java.lang.String r3 = "compilation-albums"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1a6
            goto L11d
        L1a6:
            java.lang.String r3 = r22.getTitle()
            com.airbnb.epoxy.w r2 = r0.addSwipingGridBBindingModel(r1, r2, r3, r5)
            goto L148
        L1af:
            java.lang.String r3 = "top-music-videos"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1b9
            goto L11d
        L1b9:
            r13 = r6
            r19 = r8
            r8 = r4
            goto L235
        L1bf:
            boolean r18 = r1.equals(r10)
            if (r18 != 0) goto L1c7
            goto L11d
        L1c7:
            r18 = r4
            goto L1e4
        L1ca:
            java.lang.String r3 = "top-releases"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L1d4
            goto L11d
        L1d4:
            r13 = r6
            r18 = r7
            r19 = r8
            r8 = r4
            goto L276
        L1dc:
            boolean r18 = r1.equals(r9)
            if (r18 != 0) goto L1c7
            goto L11d
        L1e4:
            java.lang.String r4 = r22.getTitle()
            r19 = r8
            r8 = r18
            com.airbnb.epoxy.w r2 = r0.addConcertModel(r1, r2, r3, r4, r5)
            r0 = r20
            r5 = r25
            r13 = r6
        L1f5:
            r18 = r7
            goto L27e
        L1f9:
            r19 = r8
            r8 = r4
            boolean r0 = r1.equals(r7)
            if (r0 != 0) goto L20b
            r0 = r20
            r5 = r25
            r13 = r6
        L207:
            r18 = r7
            goto L267
        L20b:
            java.lang.String r5 = r22.getTitle()
            r0 = r20
            r4 = r13
            r13 = r6
            r6 = r25
            com.airbnb.epoxy.w r2 = r0.addSwipingChartItemA2(r1, r2, r3, r4, r5, r6)
            r5 = r6
            goto L1f5
        L21b:
            r13 = r6
            r19 = r8
            r8 = r4
            java.lang.String r3 = "radio-shows"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L235
        L227:
            goto L207
        L228:
            r13 = r6
            r19 = r8
            r8 = r4
            java.lang.String r3 = "featured-albums"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L235
            goto L227
        L235:
            java.lang.String r3 = r22.getTitle()
            com.airbnb.epoxy.w r2 = r0.addFeatureBindingModel(r1, r2, r3, r5)
            goto L1f5
        L23e:
            r13 = r6
            r19 = r8
            r8 = r4
            boolean r3 = r1.equals(r8)
            if (r3 != 0) goto L249
            goto L227
        L249:
            java.lang.String r4 = r22.getTitle()
            r3 = r7
            r7 = 0
            r6 = r3
            r3 = 0
            r18 = r6
            r6 = 4
            com.airbnb.epoxy.w r2 = addLargeListD3BindingModel$default(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L27e
        L259:
            r13 = r6
            r18 = r7
            r19 = r8
            r8 = r4
            java.lang.String r3 = "playlists"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L276
        L267:
            r22.getTitle()
            r2.getTitle()
            java.lang.String r3 = r22.getTitle()
            r0.addSwipingGridBBindingModel(r1, r2, r3, r5)
            r2 = 0
            goto L27e
        L276:
            java.lang.String r3 = r22.getTitle()
            com.airbnb.epoxy.w r2 = r0.addSwipingGridACatalogOnlyModel(r1, r2, r3, r5)
        L27e:
            if (r2 == 0) goto L283
            r14.add(r2)
        L283:
            int r2 = r16 + 1
            r4 = r8
            r6 = r13
            r3 = r17
            r7 = r18
            r8 = r19
            r13 = r24
            goto L10e
        L291:
            r12.F(r14)
            r0.add(r12)
        L297:
            return
    }

    public static /* synthetic */ void addAbsolutePeekCarousel$default(com.apple.android.music.profiles.BaseProfileEpoxyController r6, java.lang.String r7, com.apple.android.music.mediaapi.models.internals.Relationship r8, float r9, int r10, int r11, int r12, java.lang.Object r13) {
            if (r13 != 0) goto L11
            r12 = r12 & 8
            if (r12 == 0) goto L7
            r10 = 1
        L7:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L11:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: addAbsolutePeekCarousel"
            r6.<init>(r7)
            throw r6
    }

    private static final void addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$15(java.lang.String r0, com.apple.android.music.profiles.BaseProfileEpoxyController r1, p054c8.a r2, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r3, int r4) {
            java.lang.String r2 = "similar-artists"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L14
            android.content.Context r0 = r1.ctx
            r1 = 2131100656(0x7f0603f0, float:1.78137E38)
            int r0 = r0.getColor(r1)
            r3.setBackgroundColor(r0)
        L14:
            return
    }

    private static final void addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$16(p054c8.a r0, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r1) {
            r0 = 0
            r1.setBackground(r0)
            return
    }

    private final com.airbnb.epoxy.AbstractC3245w<?> addConcertModel(java.lang.String r13, com.apple.android.music.mediaapi.models.MediaEntity r14, int r15, java.lang.String r16, int r17) {
            r12 = this;
            r0 = 1
            boolean r1 = r14 instanceof com.apple.android.music.mediaapi.models.Concert
            r2 = 0
            if (r1 == 0) goto La
            r3 = r14
            com.apple.android.music.mediaapi.models.Concert r3 = (com.apple.android.music.mediaapi.models.Concert) r3
            goto Lb
        La:
            r3 = r2
        Lb:
            if (r3 == 0) goto L12
            java.time.LocalDateTime r3 = r3.getStartLocalDateTime()
            goto L13
        L12:
            r3 = r2
        L13:
            if (r1 == 0) goto L19
            r1 = r14
            com.apple.android.music.mediaapi.models.Concert r1 = (com.apple.android.music.mediaapi.models.Concert) r1
            goto L1a
        L19:
            r1 = r2
        L1a:
            if (r1 == 0) goto L33
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getVenue()
            if (r1 == 0) goto L33
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L33
            com.apple.android.music.mediaapi.models.internals.StructuredAddress r1 = r1.getStructuredAddress()
            if (r1 == 0) goto L33
            java.lang.String r1 = r1.getCity()
            goto L34
        L33:
            r1 = r2
        L34:
            if (r3 == 0) goto L47
            java.time.Month r4 = r3.getMonth()
            if (r4 == 0) goto L47
            java.time.format.TextStyle r5 = java.time.format.TextStyle.SHORT_STANDALONE
            java.util.Locale r6 = java.util.Locale.getDefault()
            java.lang.String r4 = r4.getDisplayName(r5, r6)
            goto L48
        L47:
            r4 = r2
        L48:
            java.util.Locale r5 = java.util.Locale.getDefault()
            java.text.NumberFormat r5 = java.text.NumberFormat.getInstance(r5)
            if (r3 == 0) goto L5f
            int r3 = r3.getDayOfMonth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r3 = r5.format(r3)
            goto L60
        L5f:
            r3 = r2
        L60:
            com.apple.android.music.N r5 = new com.apple.android.music.N
            r5.<init>()
            java.lang.String r6 = r14.getId()
            java.lang.CharSequence[] r7 = new java.lang.CharSequence[r0]
            r8 = 0
            r7[r8] = r6
            r5.q(r13, r7)
            r5.t()
            r5.f38106x = r1
            android.content.Context r1 = r12.ctx
            java.lang.String r6 = "context"
            kotlin.jvm.internal.l.g(r1, r6)
            boolean r6 = r14 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r6 == 0) goto L85
            r6 = r14
            com.apple.android.music.mediaapi.models.Concert r6 = (com.apple.android.music.mediaapi.models.Concert) r6
            goto L86
        L85:
            r6 = r2
        L86:
            if (r6 == 0) goto L92
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getVenue()
            if (r6 == 0) goto L92
            java.lang.String r2 = r6.getTitle()
        L92:
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.controller.b.c.b(r1, r14, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            if (r2 == 0) goto La7
            boolean r6 = Gj.A.Q(r2)
            if (r6 == 0) goto La4
            goto La7
        La4:
            r1.append(r2)
        La7:
            if (r0 == 0) goto Lbe
            boolean r2 = Gj.A.Q(r0)
            if (r2 == 0) goto Lb0
            goto Lbe
        Lb0:
            int r2 = r1.length()
            if (r2 <= 0) goto Lbb
            java.lang.String r2 = " • "
            r1.append(r2)
        Lbb:
            r1.append(r0)
        Lbe:
            java.lang.String r0 = r1.toString()
            r5.t()
            r5.f38107y = r0
            r5.t()
            r5.f38102H = r4
            r5.t()
            r5.f38103L = r3
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r5.t()
            r5.f38104M = r15
            com.apple.android.music.profiles.x r6 = new com.apple.android.music.profiles.x
            r7 = r12
            r8 = r13
            r9 = r14
            r10 = r16
            r11 = r17
            r6.<init>(r7, r8, r9, r10, r11)
            r5.t()
            r5.f38105k = r6
            com.apple.android.music.profiles.y r15 = new com.apple.android.music.profiles.y
            r15.<init>(r14, r12, r13)
            r5.t()
            r5.l = r15
            return r5
    }

    public static /* synthetic */ com.airbnb.epoxy.AbstractC3245w addConcertModel$default(com.apple.android.music.profiles.BaseProfileEpoxyController r6, java.lang.String r7, com.apple.android.music.mediaapi.models.MediaEntity r8, int r9, java.lang.String r10, int r11, int r12, java.lang.Object r13) {
            if (r13 != 0) goto L12
            r12 = r12 & 8
            if (r12 == 0) goto L7
            r10 = 0
        L7:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            com.airbnb.epoxy.w r6 = r0.addConcertModel(r1, r2, r3, r4, r5)
            return r6
        L12:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: addConcertModel"
            r6.<init>(r7)
            throw r6
    }

    private static final void addConcertModel$lambda$4(com.apple.android.music.profiles.BaseProfileEpoxyController r7, java.lang.String r8, com.apple.android.music.mediaapi.models.MediaEntity r9, java.lang.String r10, int r11, com.apple.android.music.N r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
            androidx.databinding.ViewDataBinding r12 = r13.f37500a
            boolean r13 = r12 instanceof p338q8.Y1
            if (r13 == 0) goto L9
            q8.Y1 r12 = (p338q8.Y1) r12
            goto La
        L9:
            r12 = 0
        La:
            if (r12 == 0) goto L27
            android.view.View r2 = r12.f30564d
            java.lang.String r13 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r13)
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            r4 = r14
            r0.setOnClickListeners(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.listennow.n r7 = new com.apple.android.music.listennow.n
            r7.<init>(r3, r0, r4)
            com.apple.android.music.common.views.TintableImageView r8 = r12.f71603a0
            r8.setOnClickListener(r7)
            goto L2a
        L27:
            r0 = r7
            r1 = r8
            r3 = r9
        L2a:
            r0.configureImpressions(r1, r3)
            return
    }

    private static final void addConcertModel$lambda$4$lambda$3$lambda$2(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.profiles.BaseProfileEpoxyController r2, int r3, android.view.View r4) {
            r1.getTitle()
            r1.getId()
            com.apple.android.music.common.t0 r2 = r2.getProfilePageViewController()
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r2.q(r1, r4, r3, r0)
            return
    }

    private static final void addConcertModel$lambda$5(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.N r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 4
            if (r5 != r3) goto L12
            r0.configureImpressions(r1, r2)
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.b(r1)
            return
        L12:
            N8.d r1 = r0.impressionLogger
            if (r1 == 0) goto L1a
            r3 = 0
            r1.i(r2, r3)
        L1a:
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.l(r1)
        L25:
            return
    }

    private final com.airbnb.epoxy.AbstractC3245w<?> addFeatureBindingModel(java.lang.String r12, com.apple.android.music.mediaapi.models.MediaEntity r13, java.lang.String r14, int r15) {
            r11 = this;
            ai.t r0 = p223ka.d.f62653a
            java.lang.String r0 = ka.d.a.k(r13)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r13.getAttributes()
            r2 = 0
            if (r1 == 0) goto L18
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r1 = r1.getEditorialNotes()
            if (r1 == 0) goto L18
            java.lang.String r1 = r1.getShort()
            goto L19
        L18:
            r1 = r2
        L19:
            java.lang.String r3 = "featured-albums"
            boolean r3 = kotlin.jvm.internal.l.c(r12, r3)
            r13.getTitle()
            r13.isFavorite()
            com.apple.android.music.a0 r4 = new com.apple.android.music.a0
            r4.<init>()
            java.lang.String r5 = r13.getId()
            r6 = 1
            java.lang.CharSequence[] r6 = new java.lang.CharSequence[r6]
            r7 = 0
            r6[r7] = r5
            r4.q(r12, r6)
            java.lang.String r5 = r13.getTitle()
            r4.t()
            r4.f38288x = r5
            boolean r5 = r13.isExplicit()
            r4.t()
            r4.f38286U = r5
            boolean r5 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r13)
            r4.t()
            r4.f38285T = r5
            if (r3 == 0) goto L55
            goto L56
        L55:
            r2 = r0
        L56:
            r4.t()
            r4.f38289y = r2
            if (r3 == 0) goto L66
            if (r1 == 0) goto L67
            int r2 = r1.length()
            if (r2 != 0) goto L66
            goto L67
        L66:
            r0 = r1
        L67:
            r4.t()
            r4.f38281H = r0
            java.lang.String r0 = r13.getImageUrl()
            r4.t()
            r4.f38283M = r0
            int r0 = r13.getContentType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.t()
            r4.f38282L = r0
            float r0 = r13.getImageAspectRatio()
            r4.t()
            r4.f38284Q = r0
            com.apple.android.music.profiles.z r5 = new com.apple.android.music.profiles.z
            r6 = r11
            r7 = r12
            r8 = r13
            r9 = r14
            r10 = r15
            r5.<init>(r6, r7, r8, r9, r10)
            r4.t()
            r4.f38287k = r5
            com.apple.android.music.profiles.e r11 = new com.apple.android.music.profiles.e
            r11.<init>(r6, r7, r8)
            r4.t()
            r4.l = r11
            return r4
    }

    private static final void addFeatureBindingModel$lambda$45(com.apple.android.music.profiles.BaseProfileEpoxyController r7, java.lang.String r8, com.apple.android.music.mediaapi.models.MediaEntity r9, java.lang.String r10, int r11, com.apple.android.music.C3250a0 r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
            androidx.databinding.ViewDataBinding r12 = r13.f37500a
            boolean r13 = r12 instanceof p338q8.AbstractC5837c4
            if (r13 == 0) goto L9
            q8.c4 r12 = (p338q8.AbstractC5837c4) r12
            goto La
        L9:
            r12 = 0
        La:
            if (r12 == 0) goto L1d
            java.lang.String r13 = "getRoot(...)"
            android.view.View r2 = r12.f30564d
            kotlin.jvm.internal.l.f(r2, r13)
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            r4 = r14
            r0.setOnClickListeners(r1, r2, r3, r4, r5, r6)
            goto L20
        L1d:
            r0 = r7
            r1 = r8
            r3 = r9
        L20:
            r0.configureImpressions(r1, r3)
            return
    }

    private static final void addFeatureBindingModel$lambda$46(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.C3250a0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 4
            if (r5 != r3) goto L12
            r0.configureImpressions(r1, r2)
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.b(r1)
            return
        L12:
            N8.d r1 = r0.impressionLogger
            if (r1 == 0) goto L1a
            r3 = 0
            r1.i(r2, r3)
        L1a:
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.l(r1)
        L25:
            return
    }

    private final void addItemToEditSession(com.apple.android.music.mediaapi.models.MediaEntity r4, boolean r5) {
            r3 = this;
            r0 = 0
            if (r5 == 0) goto L19
            J9.a r5 = r3.editSession
            if (r5 == 0) goto Ld
            r1 = 14
            r2 = 0
            J9.a.e(r5, r4, r0, r2, r1)
        Ld:
            java.lang.String r4 = r4.getId()
            if (r4 == 0) goto L18
            java.util.Set<java.lang.String> r3 = r3.selectedItemIds
            r3.add(r4)
        L18:
            return
        L19:
            J9.a r5 = r3.editSession
            if (r5 == 0) goto L20
            r5.n(r4, r0)
        L20:
            java.util.Set<java.lang.String> r3 = r3.selectedItemIds
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.String r4 = r4.getId()
            java.util.Collection r3 = kotlin.jvm.internal.J.a(r3)
            r3.remove(r4)
            return
    }

    private final com.airbnb.epoxy.AbstractC3245w<?> addLargeListD3BindingModel(java.lang.String r9, com.apple.android.music.mediaapi.models.MediaEntity r10, int r11, java.lang.String r12, int r13) {
            r8 = this;
            r0 = 0
            r4 = 1
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r8.getCurrentData()
            boolean r5 = r5 instanceof com.apple.android.music.mediaapi.models.Artist
            if (r5 == 0) goto L83
            ai.t r5 = p223ka.d.f62653a
            android.content.Context r5 = r8.ctx
            java.lang.String r5 = ka.d.a.e(r5, r10)
            if (r5 != 0) goto L15
            r5 = r12
        L15:
            com.apple.android.music.A1 r6 = new com.apple.android.music.A1
            r6.<init>()
            java.lang.String r7 = r10.getId()
            java.lang.CharSequence[] r4 = new java.lang.CharSequence[r4]
            r4[r0] = r7
            r6.q(r9, r4)
            r6.t()
            r6.f37856y = r5
            java.lang.String r0 = r10.getTitle()
            r6.t()
            r6.f37847H = r0
            boolean r0 = r10.isExplicit()
            r6.t()
            r6.f37853V = r0
            boolean r0 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r10)
            r6.t()
            r6.f37852U = r0
            android.content.Context r0 = r8.ctx
            java.lang.String r0 = ka.d.a.i(r0, r10)
            r6.t()
            r6.f37848L = r0
            java.lang.String r0 = r10.getImageUrl()
            r6.t()
            r6.f37849M = r0
            java.lang.String r0 = r10.getArtworkBGColor()
            r6.t()
            r6.f37850Q = r0
            r6.t()
            r0 = 100
            r6.f37851T = r0
            com.apple.android.music.profiles.h r0 = new com.apple.android.music.profiles.h
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r6.t()
            r6.f37854k = r0
            com.apple.android.music.profiles.i r0 = new com.apple.android.music.profiles.i
            r0.<init>(r10, r8, r9)
            r6.t()
            r6.f37855x = r0
            return r6
        L83:
            com.apple.android.music.m0 r7 = new com.apple.android.music.m0
            r7.<init>()
            java.lang.String r5 = r10.getId()
            java.lang.CharSequence[] r4 = new java.lang.CharSequence[r4]
            r4[r0] = r5
            r7.q(r9, r4)
            java.lang.String r0 = r10.getTitle()
            r7.t()
            r7.f45332L = r0
            boolean r0 = r10.isExplicit()
            r7.t()
            r7.f45336U = r0
            boolean r0 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r10)
            r7.t()
            r7.f45337V = r0
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r10.getAttributes()
            if (r0 == 0) goto Lc1
            java.util.Date r0 = r0.getReleaseDate()
            if (r0 == 0) goto Lc1
            java.text.Format r4 = r8.RELEASE_YEAR_FORMAT
            java.lang.String r0 = r4.format(r0)
            goto Lc2
        Lc1:
            r0 = 0
        Lc2:
            r7.t()
            r7.f45331H = r0
            java.lang.String r0 = r10.getSubtitle()
            r7.t()
            r7.f45333M = r0
            java.lang.String r0 = r10.getImageUrl()
            r7.t()
            r7.f45339x = r0
            java.lang.String r0 = r10.getArtworkBGColor()
            r7.t()
            r7.f45340y = r0
            int r0 = r10.getContentType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.t()
            r7.f45334Q = r0
            float r0 = r10.getImageAspectRatio()
            r7.t()
            r7.f45335T = r0
            com.apple.android.music.profiles.j r0 = new com.apple.android.music.profiles.j
            r4 = r8
            r5 = r9
            r3 = r10
            r1 = r11
            r6 = r12
            r2 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.t()
            r7.f45338k = r0
            com.apple.android.music.profiles.k r0 = new com.apple.android.music.profiles.k
            r0.<init>(r10, r8, r9)
            r7.t()
            r7.l = r0
            return r7
    }

    public static /* synthetic */ com.airbnb.epoxy.AbstractC3245w addLargeListD3BindingModel$default(com.apple.android.music.profiles.BaseProfileEpoxyController r6, java.lang.String r7, com.apple.android.music.mediaapi.models.MediaEntity r8, int r9, java.lang.String r10, int r11, int r12, java.lang.Object r13) {
            if (r13 != 0) goto L17
            r13 = r12 & 4
            if (r13 == 0) goto L7
            r9 = 1
        L7:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto Ld
            r10 = 0
        Ld:
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            com.airbnb.epoxy.w r6 = r0.addLargeListD3BindingModel(r1, r2, r3, r4, r5)
            return r6
        L17:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: addLargeListD3BindingModel"
            r6.<init>(r7)
            throw r6
    }

    private static final void addLargeListD3BindingModel$lambda$28(com.apple.android.music.profiles.BaseProfileEpoxyController r7, java.lang.String r8, com.apple.android.music.mediaapi.models.MediaEntity r9, java.lang.String r10, int r11, com.apple.android.music.A1 r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
            androidx.databinding.ViewDataBinding r12 = r13.f37500a
            boolean r13 = r12 instanceof p338q8.We
            if (r13 == 0) goto L9
            q8.We r12 = (p338q8.We) r12
            goto La
        L9:
            r12 = 0
        La:
            if (r12 == 0) goto L39
            android.view.View r2 = r12.f30564d
            java.lang.String r13 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r13)
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            r4 = r14
            r0.setOnClickListeners(r1, r2, r3, r4, r5, r6)
            boolean r7 = r0.isAddMusicMode
            com.apple.android.music.common.SwipingPageHeaderActionButton r8 = r12.f71459Y
            if (r7 == 0) goto L28
            r7 = 8
            r8.setVisibility(r7)
            goto L3c
        L28:
            r7 = 0
            r8.setVisibility(r7)
            r8.setMediaEntity(r3)
            D9.b r7 = new D9.b
            r9 = 4
            r7.<init>(r0, r9)
            r8.setOnClickListener(r7)
            goto L3c
        L39:
            r0 = r7
            r1 = r8
            r3 = r9
        L3c:
            r0.configureImpressions(r1, r3)
            return
    }

    private static final void addLargeListD3BindingModel$lambda$28$lambda$27$lambda$26(com.apple.android.music.profiles.BaseProfileEpoxyController r3, android.view.View r4) {
            boolean r0 = r4 instanceof com.apple.android.music.common.SwipingPageHeaderActionButton
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r4
            com.apple.android.music.common.SwipingPageHeaderActionButton r0 = (com.apple.android.music.common.SwipingPageHeaderActionButton) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto L11
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getMediaEntity()
            goto L12
        L11:
            r0 = r1
        L12:
            if (r0 == 0) goto L19
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r0.getLibraryAttributes()
            goto L1a
        L19:
            r2 = r1
        L1a:
            java.util.Objects.toString(r2)
            com.apple.android.music.common.t0 r3 = r3.getProfilePageViewController()
            if (r0 == 0) goto L27
            com.apple.android.music.model.CollectionItemView r1 = r0.toCollectionItemView(r1)
        L27:
            r3.t(r4, r1)
            return
    }

    private static final void addLargeListD3BindingModel$lambda$29(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.A1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 4
            if (r5 != r3) goto L12
            r0.configureImpressions(r1, r2)
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.b(r1)
            return
        L12:
            N8.d r1 = r0.impressionLogger
            if (r1 == 0) goto L1a
            r3 = 0
            r1.i(r2, r3)
        L1a:
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.l(r1)
        L25:
            return
    }

    private static final void addLargeListD3BindingModel$lambda$32(com.apple.android.music.profiles.BaseProfileEpoxyController r7, java.lang.String r8, com.apple.android.music.mediaapi.models.MediaEntity r9, int r10, java.lang.String r11, int r12, com.apple.android.music.C3775m0 r13, com.airbnb.epoxy.AbstractC3235l.a r14, int r15) {
            androidx.databinding.ViewDataBinding r13 = r14.f37500a
            boolean r14 = r13 instanceof p338q8.Q7
            if (r14 == 0) goto L9
            q8.Q7 r13 = (p338q8.Q7) r13
            goto La
        L9:
            r13 = 0
        La:
            if (r13 == 0) goto L2a
            int r10 = r15 % r10
            if (r10 != 0) goto L13
            r10 = 8
            goto L14
        L13:
            r10 = 0
        L14:
            android.view.View r14 = r13.f70894Z
            r14.setVisibility(r10)
            java.lang.String r10 = "getRoot(...)"
            android.view.View r2 = r13.f30564d
            kotlin.jvm.internal.l.f(r2, r10)
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r11
            r6 = r12
            r4 = r15
            r0.setOnClickListeners(r1, r2, r3, r4, r5, r6)
            goto L2d
        L2a:
            r0 = r7
            r1 = r8
            r3 = r9
        L2d:
            r0.configureImpressions(r1, r3)
            return
    }

    private static final void addLargeListD3BindingModel$lambda$33(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.C3775m0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 4
            if (r5 != r3) goto L12
            r0.configureImpressions(r1, r2)
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.b(r1)
            return
        L12:
            N8.d r1 = r0.impressionLogger
            if (r1 == 0) goto L1a
            r3 = 0
            r1.i(r2, r3)
        L1a:
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.l(r1)
        L25:
            return
    }

    private final com.airbnb.epoxy.AbstractC3245w<?> addStackedGridFVideoBindingModel(java.lang.String r9, com.apple.android.music.mediaapi.models.MediaEntity r10, java.lang.String r11, int r12) {
            r8 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r10.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.Long r0 = r0.getDurationInMilliseconds()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.String r0 = r8.getVideoDuration(r0)
            r10.getTitle()
            r10.getId()
            com.apple.android.music.m1 r1 = new com.apple.android.music.m1
            r1.<init>()
            java.lang.String r2 = r10.getId()
            r3 = 1
            java.lang.CharSequence[] r3 = new java.lang.CharSequence[r3]
            r4 = 0
            r3[r4] = r2
            r1.q(r9, r3)
            java.lang.String r2 = r10.getTitle()
            r1.t()
            r1.f45348y = r2
            boolean r2 = r10.isExplicit()
            r1.t()
            r1.f45344Q = r2
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r10)
            r1.t()
            r1.f45345T = r2
            r1.t()
            r1.f45341H = r0
            java.lang.String r0 = r10.getImageUrl()
            r1.t()
            r1.f45342L = r0
            java.lang.String r0 = r10.getArtworkBGColor()
            r1.t()
            r1.f45343M = r0
            float r0 = r10.getImageAspectRatio()
            r1.t()
            r1.f45347x = r0
            com.apple.android.music.profiles.t r2 = new com.apple.android.music.profiles.t
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r1.t()
            r1.f45346k = r2
            com.apple.android.music.profiles.u r8 = new com.apple.android.music.profiles.u
            r8.<init>(r5, r3, r4)
            r1.t()
            r1.l = r8
            return r1
    }

    private static final void addStackedGridFVideoBindingModel$lambda$36(com.apple.android.music.profiles.BaseProfileEpoxyController r7, java.lang.String r8, com.apple.android.music.mediaapi.models.MediaEntity r9, java.lang.String r10, int r11, com.apple.android.music.m1 r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
            androidx.databinding.ViewDataBinding r12 = r13.f37500a
            boolean r13 = r12 instanceof p338q8.AbstractC5915ge
            if (r13 == 0) goto L9
            q8.ge r12 = (p338q8.AbstractC5915ge) r12
            goto La
        L9:
            r12 = 0
        La:
            if (r12 == 0) goto L1d
            java.lang.String r13 = "getRoot(...)"
            android.view.View r2 = r12.f30564d
            kotlin.jvm.internal.l.f(r2, r13)
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            r4 = r14
            r0.setOnClickListeners(r1, r2, r3, r4, r5, r6)
            goto L20
        L1d:
            r0 = r7
            r1 = r8
            r3 = r9
        L20:
            r0.configureImpressions(r1, r3)
            return
    }

    private static final void addStackedGridFVideoBindingModel$lambda$37(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.m1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 4
            if (r5 != r3) goto L12
            r0.configureImpressions(r1, r2)
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.b(r1)
            return
        L12:
            N8.d r1 = r0.impressionLogger
            if (r1 == 0) goto L1a
            r3 = 0
            r1.i(r2, r3)
        L1a:
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.l(r1)
        L25:
            return
    }

    private final com.airbnb.epoxy.AbstractC3245w<?> addSwipingChartItemA2(java.lang.String r10, com.apple.android.music.mediaapi.models.MediaEntity r11, int r12, int r13, java.lang.String r14, int r15) {
            r9 = this;
            r11.getTitle()
            r11.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r11.getLibraryAttributes()
            r9.isItemInEditSession(r11)
            java.util.Objects.toString(r0)
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            int r0 = com.apple.android.music.download.controller.a.i(r11)
            com.apple.android.music.s1 r6 = new com.apple.android.music.s1
            r6.<init>()
            java.lang.String r4 = r11.getId()
            r5 = 1
            java.lang.CharSequence[] r7 = new java.lang.CharSequence[r5]
            r8 = 0
            r7[r8] = r4
            r6.q(r10, r7)
            java.lang.String r4 = r11.getTitle()
            r6.t()
            r6.f48704L = r4
            boolean r4 = r11.isExplicit()
            r6.t()
            r6.f48715b0 = r4
            boolean r4 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r11)
            r6.t()
            r6.f48714a0 = r4
            ai.t r4 = p223ka.d.f62653a
            java.lang.String r4 = ka.d.a.k(r11)
            r6.t()
            r6.f48706Q = r4
            java.lang.String r4 = r11.getImageUrl()
            r6.t()
            r6.f48718x = r4
            java.lang.String r4 = r11.getArtworkBGColor()
            r6.t()
            r6.f48719y = r4
            r6.t()
            r6.f48712Y = r5
            int r4 = r11.getContentType()
            r6.t()
            r6.f48707T = r4
            java.lang.Long r4 = r11.getPersistentId()
            if (r4 == 0) goto L7c
            long r4 = r4.longValue()
            goto L7e
        L7c:
            r4 = 0
        L7e:
            r6.t()
            r6.f48711X = r4
            r6.t()
            r6.f48709V = r0
            boolean r0 = r9.isAddMusicMode
            r6.t()
            r6.f48713Z = r0
            boolean r0 = r9.isItemInEditSession(r11)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.t()
            r6.f48710W = r0
            float r0 = r11.getImageAspectRatio()
            r6.t()
            r6.f48708U = r0
            int r0 = r12 % r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.t()
            r6.f48705M = r0
            com.apple.android.music.profiles.f r0 = new com.apple.android.music.profiles.f
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r6.t()
            r6.f48717k = r0
            com.apple.android.music.profiles.g r0 = new com.apple.android.music.profiles.g
            r0.<init>(r9, r10, r11, r8)
            r6.t()
            r6.l = r0
            return r6
    }

    public static /* synthetic */ com.airbnb.epoxy.AbstractC3245w addSwipingChartItemA2$default(com.apple.android.music.profiles.BaseProfileEpoxyController r7, java.lang.String r8, com.apple.android.music.mediaapi.models.MediaEntity r9, int r10, int r11, java.lang.String r12, int r13, int r14, java.lang.Object r15) {
            if (r15 != 0) goto L13
            r14 = r14 & 16
            if (r14 == 0) goto L7
            r12 = 0
        L7:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            com.airbnb.epoxy.w r7 = r0.addSwipingChartItemA2(r1, r2, r3, r4, r5, r6)
            return r7
        L13:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.String r8 = "Super calls with default arguments not supported in this target, function: addSwipingChartItemA2"
            r7.<init>(r8)
            throw r7
    }

    private static final void addSwipingChartItemA2$lambda$23(com.apple.android.music.profiles.BaseProfileEpoxyController r7, java.lang.String r8, com.apple.android.music.mediaapi.models.MediaEntity r9, java.lang.String r10, int r11, com.apple.android.music.s1 r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
            androidx.databinding.ViewDataBinding r12 = r13.f37500a
            boolean r13 = r12 instanceof p338q8.AbstractC6219ye
            if (r13 == 0) goto L9
            q8.ye r12 = (p338q8.AbstractC6219ye) r12
            goto La
        L9:
            r12 = 0
        La:
            if (r12 == 0) goto L37
            android.view.View r2 = r12.f30564d
            java.lang.String r13 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r13)
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            r4 = r14
            r0.setOnClickListeners(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.common.SwipingTrackActionButton r7 = r12.f73978g0
            r7.setMediaEntity(r3)
            com.apple.android.music.profiles.l r7 = new com.apple.android.music.profiles.l
            r7.<init>(r3, r0)
            android.widget.ImageView r8 = r12.f73974c0
            r8.setOnClickListener(r7)
            com.apple.android.music.profiles.m r7 = new com.apple.android.music.profiles.m
            r8 = 0
            r7.<init>(r0, r3, r8)
            com.apple.android.music.common.views.CustomCheckBox r8 = r12.f73975d0
            r8.setOnCheckedChangeListener(r7)
            goto L3a
        L37:
            r0 = r7
            r1 = r8
            r3 = r9
        L3a:
            r0.configureImpressions(r1, r3)
            return
    }

    private static final void addSwipingChartItemA2$lambda$23$lambda$22$lambda$20(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.profiles.BaseProfileEpoxyController r3, android.view.View r4) {
            r2.getTitle()
            r2.getId()
            r2.getPersistentId()
            com.apple.android.music.common.t0 r3 = r3.getProfilePageViewController()
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1 = 0
            r3.q(r2, r4, r0, r1)
            return
    }

    private static final void addSwipingChartItemA2$lambda$23$lambda$22$lambda$21(com.apple.android.music.profiles.BaseProfileEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, android.widget.CompoundButton r3, boolean r4) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.addItemToEditSession(r2, r4)
            return
    }

    private static final void addSwipingChartItemA2$lambda$24(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.s1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 4
            if (r5 != r3) goto L12
            r0.configureImpressions(r1, r2)
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.b(r1)
            return
        L12:
            N8.d r1 = r0.impressionLogger
            if (r1 == 0) goto L1a
            r3 = 0
            r1.i(r2, r3)
        L1a:
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.l(r1)
        L25:
            return
    }

    private final com.airbnb.epoxy.AbstractC3245w<?> addSwipingGridACatalogOnlyModel(java.lang.String r9, com.apple.android.music.mediaapi.models.MediaEntity r10, java.lang.String r11, int r12) {
            r8 = this;
            int r0 = r9.hashCode()
            r1 = 0
            switch(r0) {
                case 352733998: goto L3e;
                case 410890120: goto L24;
                case 1310418917: goto L1b;
                case 1353476322: goto L12;
                case 2094531883: goto L9;
                default: goto L8;
            }
        L8:
            goto L46
        L9:
            java.lang.String r0 = "singles"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L4b
            goto L46
        L12:
            java.lang.String r0 = "full-albums"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L4b
            goto L46
        L1b:
            java.lang.String r0 = "live-albums"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L4b
            goto L46
        L24:
            java.lang.String r0 = "more-to-hear"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L2d
            goto L46
        L2d:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r10.getAttributes()
            if (r0 == 0) goto L5b
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L5b
            java.lang.String r1 = r0.getStandard()
            goto L5b
        L3e:
            java.lang.String r0 = "compilation-albums"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L4b
        L46:
            java.lang.String r1 = r10.getSubtitle()
            goto L5b
        L4b:
            ai.t r0 = p223ka.d.f62653a
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r10.getAttributes()
            if (r0 == 0) goto L57
            java.util.Date r1 = r0.getReleaseDate()
        L57:
            java.lang.String r1 = ka.d.a.f(r1)
        L5b:
            r10.getTitle()
            r10.getId()
            r10.isFavorite()
            com.apple.android.music.v1 r0 = new com.apple.android.music.v1
            r0.<init>()
            java.lang.String r2 = r10.getId()
            r3 = 1
            java.lang.CharSequence[] r3 = new java.lang.CharSequence[r3]
            r4 = 0
            r3[r4] = r2
            r0.q(r9, r3)
            java.lang.String r2 = r10.getTitle()
            r0.t()
            r0.f51511Q = r2
            boolean r2 = r10.isExplicit()
            r0.t()
            r0.f51517Y = r2
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r10)
            r0.t()
            r0.f51518Z = r2
            r0.t()
            r0.f51512T = r1
            java.lang.String r1 = r10.getImageUrl()
            r0.t()
            r0.f51525y = r1
            java.lang.String r1 = r10.getArtworkBGColor()
            r0.t()
            r0.f51508H = r1
            int r1 = r10.getContentType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.t()
            r0.f51514V = r1
            int r1 = r10.getContentType()
            r2 = 6
            if (r1 != r2) goto Lbf
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.CIRCLE
            goto Lc1
        Lbf:
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.SQUARE
        Lc1:
            r0.t()
            r0.f51510M = r1
            float r1 = r10.getImageAspectRatio()
            r0.t()
            r0.f51515W = r1
            com.apple.android.music.profiles.n r2 = new com.apple.android.music.profiles.n
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r0.t()
            r0.f51523k = r2
            com.apple.android.music.profiles.o r8 = new com.apple.android.music.profiles.o
            r8.<init>(r5, r3, r4)
            r0.t()
            r0.f51524x = r8
            return r0
    }

    private static final void addSwipingGridACatalogOnlyModel$lambda$39(com.apple.android.music.profiles.BaseProfileEpoxyController r7, java.lang.String r8, com.apple.android.music.mediaapi.models.MediaEntity r9, java.lang.String r10, int r11, com.apple.android.music.v1 r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
            androidx.databinding.ViewDataBinding r12 = r13.f37500a
            boolean r13 = r12 instanceof p338q8.Me
            if (r13 == 0) goto L9
            q8.Me r12 = (p338q8.Me) r12
            goto La
        L9:
            r12 = 0
        La:
            if (r12 == 0) goto L1d
            java.lang.String r13 = "getRoot(...)"
            android.view.View r2 = r12.f30564d
            kotlin.jvm.internal.l.f(r2, r13)
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            r4 = r14
            r0.setOnClickListeners(r1, r2, r3, r4, r5, r6)
            goto L20
        L1d:
            r0 = r7
            r1 = r8
            r3 = r9
        L20:
            r0.configureImpressions(r1, r3)
            return
    }

    private static final void addSwipingGridACatalogOnlyModel$lambda$40(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.v1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 4
            if (r5 != r3) goto L12
            r0.configureImpressions(r1, r2)
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.b(r1)
            return
        L12:
            N8.d r1 = r0.impressionLogger
            if (r1 == 0) goto L1a
            r3 = 0
            r1.i(r2, r3)
        L1a:
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.l(r1)
        L25:
            return
    }

    private final com.airbnb.epoxy.AbstractC3245w<?> addSwipingGridBBindingModel(java.lang.String r9, com.apple.android.music.mediaapi.models.MediaEntity r10, java.lang.String r11, int r12) {
            r8 = this;
            int r0 = r9.hashCode()
            r1 = 0
            switch(r0) {
                case 352733998: goto L3e;
                case 410890120: goto L24;
                case 1310418917: goto L1b;
                case 1353476322: goto L12;
                case 2094531883: goto L9;
                default: goto L8;
            }
        L8:
            goto L46
        L9:
            java.lang.String r0 = "singles"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L4b
            goto L46
        L12:
            java.lang.String r0 = "full-albums"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L4b
            goto L46
        L1b:
            java.lang.String r0 = "live-albums"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L4b
            goto L46
        L24:
            java.lang.String r0 = "more-to-hear"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L2d
            goto L46
        L2d:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r10.getAttributes()
            if (r0 == 0) goto L5b
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L5b
            java.lang.String r1 = r0.getStandard()
            goto L5b
        L3e:
            java.lang.String r0 = "compilation-albums"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L4b
        L46:
            java.lang.String r1 = r10.getSubtitle()
            goto L5b
        L4b:
            ai.t r0 = p223ka.d.f62653a
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r10.getAttributes()
            if (r0 == 0) goto L57
            java.util.Date r1 = r0.getReleaseDate()
        L57:
            java.lang.String r1 = ka.d.a.f(r1)
        L5b:
            r10.getTitle()
            r10.getId()
            r10.isFavorite()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r10.getAttributes()
            if (r0 == 0) goto L6d
            r0.getUrl()
        L6d:
            com.apple.android.music.y1 r0 = new com.apple.android.music.y1
            r0.<init>()
            java.lang.String r2 = r10.getId()
            r3 = 1
            java.lang.CharSequence[] r3 = new java.lang.CharSequence[r3]
            r4 = 0
            r3[r4] = r2
            r0.q(r9, r3)
            java.lang.String r2 = r10.getTitle()
            r0.t()
            r0.f51704Q = r2
            boolean r2 = r10.isExplicit()
            r0.t()
            r0.f51709X = r2
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r10)
            r0.t()
            r0.f51710Y = r2
            r0.t()
            r0.f51705T = r1
            java.lang.String r1 = r10.getImageUrl()
            r0.t()
            r0.f51715y = r1
            java.lang.String r1 = r10.getArtworkBGColor()
            r0.t()
            r0.f51701H = r1
            int r1 = r10.getContentType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.t()
            r0.f51707V = r1
            int r1 = r10.getContentType()
            r2 = 6
            if (r1 != r2) goto Lc8
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.CIRCLE
            goto Lca
        Lc8:
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.SQUARE
        Lca:
            r0.t()
            r0.f51703M = r1
            float r1 = r10.getImageAspectRatio()
            r0.t()
            r0.f51708W = r1
            com.apple.android.music.profiles.p r2 = new com.apple.android.music.profiles.p
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r0.t()
            r0.f51713k = r2
            com.apple.android.music.profiles.q r8 = new com.apple.android.music.profiles.q
            r8.<init>(r5, r3, r4)
            r0.t()
            r0.f51714x = r8
            return r0
    }

    private static final void addSwipingGridBBindingModel$lambda$42(com.apple.android.music.profiles.BaseProfileEpoxyController r7, java.lang.String r8, com.apple.android.music.mediaapi.models.MediaEntity r9, java.lang.String r10, int r11, com.apple.android.music.y1 r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
            androidx.databinding.ViewDataBinding r12 = r13.f37500a
            boolean r13 = r12 instanceof p338q8.Se
            if (r13 == 0) goto L9
            q8.Se r12 = (p338q8.Se) r12
            goto La
        L9:
            r12 = 0
        La:
            if (r12 == 0) goto L1d
            java.lang.String r13 = "getRoot(...)"
            android.view.View r2 = r12.f30564d
            kotlin.jvm.internal.l.f(r2, r13)
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            r4 = r14
            r0.setOnClickListeners(r1, r2, r3, r4, r5, r6)
            goto L20
        L1d:
            r0 = r7
            r1 = r8
            r3 = r9
        L20:
            r0.configureImpressions(r1, r3)
            return
    }

    private static final void addSwipingGridBBindingModel$lambda$43(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.y1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 4
            if (r5 != r3) goto L12
            r0.configureImpressions(r1, r2)
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.b(r1)
            return
        L12:
            N8.d r1 = r0.impressionLogger
            if (r1 == 0) goto L1a
            r3 = 0
            r1.i(r2, r3)
        L1a:
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L25
            java.lang.String r1 = r2.getId()
            r0.l(r1)
        L25:
            return
    }

    private final void addViewHeader(java.lang.String r10, com.apple.android.music.mediaapi.models.internals.Relationship r11, int r12, java.lang.String r13) {
            r9 = this;
            boolean r0 = r9.isChevronVisible(r10, r11)
            if (r13 != 0) goto Lb
            java.lang.String r1 = r11.getTitle()
            goto Lc
        Lb:
            r1 = r13
        Lc:
            r11.setTitle(r1)
            boolean r2 = r9.firstConcertShelfIsReached
            if (r2 != 0) goto L19
            int r2 = r9.firstConcertShelfEpoxyIndex
            int r2 = r2 + 1
            r9.firstConcertShelfEpoxyIndex = r2
        L19:
            com.apple.android.music.F0 r2 = new com.apple.android.music.F0
            r2.<init>()
            r2.p(r10)
            if (r0 == 0) goto L2c
            ai.t r3 = p223ka.d.f62653a
            android.content.Context r3 = r9.ctx
            android.text.SpannableString r1 = ka.d.a.j(r3, r1)
            goto L32
        L2c:
            android.text.SpannableString r3 = new android.text.SpannableString
            r3.<init>(r1)
            r1 = r3
        L32:
            r2.O(r1)
            r1 = 0
            r2.N(r1)
            boolean r1 = r9.isAddMusicMode
            if (r1 == 0) goto L53
            android.content.Context r1 = r9.ctx
            android.content.res.Resources r1 = r1.getResources()
            r3 = 2131166503(0x7f070527, float:1.7947253E38)
            float r1 = r1.getDimension(r3)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2.t()
            r2.f37976M = r1
        L53:
            r1 = 0
            if (r0 == 0) goto L5c
            com.apple.android.music.profiles.v r0 = new com.apple.android.music.profiles.v
            r0.<init>(r11, r9, r10)
            goto L5d
        L5c:
            r0 = r1
        L5d:
            r2.t()
            if (r0 != 0) goto L65
            r2.f37981W = r1
            goto L6c
        L65:
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r0)
            r2.f37981W = r1
        L6c:
            J4.M r0 = new J4.M
            r1 = 2
            r0.<init>(r10, r1, r9)
            r2.t()
            r2.f37982k = r0
            J4.N r0 = new J4.N
            r0.<init>(r10, r9)
            r2.t()
            r2.l = r0
            com.apple.android.music.profiles.w r3 = new com.apple.android.music.profiles.w
            r4 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            r2.t()
            r2.f37983x = r3
            r4.add(r2)
            return
    }

    public static /* synthetic */ void addViewHeader$default(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.internals.Relationship r2, int r3, java.lang.String r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto Lb
            r5 = r5 & 8
            if (r5 == 0) goto L7
            r4 = 0
        L7:
            r0.addViewHeader(r1, r2, r3, r4)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: addViewHeader"
            r0.<init>(r1)
            throw r0
    }

    private static final void addViewHeader$lambda$13$lambda$11(java.lang.String r1, com.apple.android.music.profiles.BaseProfileEpoxyController r2, com.apple.android.music.F0 r3, com.airbnb.epoxy.AbstractC3235l.a r4) {
            r3 = 0
            if (r4 == 0) goto L6
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto L7
        L6:
            r4 = r3
        L7:
            boolean r0 = r4 instanceof p338q8.AbstractC6147ua
            if (r0 == 0) goto Le
            r3 = r4
            q8.ua r3 = (p338q8.AbstractC6147ua) r3
        Le:
            if (r3 == 0) goto L22
            java.lang.String r4 = "similar-artists"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L22
            java.lang.String r1 = "headerSectionLinked"
            android.widget.LinearLayout r3 = r3.f73638X
            kotlin.jvm.internal.l.f(r3, r1)
            r2.undoSimilarArtistHeaderAdjustments(r3)
        L22:
            return
    }

    private static final void addViewHeader$lambda$13$lambda$12(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.internals.Relationship r2, int r3, java.lang.String r4, com.apple.android.music.F0 r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            r5 = 4
            if (r7 != r5) goto Le
            r0.configureHeaderImpressions(r1, r2, r3, r4)
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L1c
            r0.b(r1)
            return
        Le:
            N8.d r2 = r0.impressionLogger
            if (r2 == 0) goto L15
            r2.j(r1)
        L15:
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L1c
            r0.l(r1)
        L1c:
            return
    }

    private static final void addViewHeader$lambda$13$lambda$7(java.lang.String r6, com.apple.android.music.profiles.BaseProfileEpoxyController r7, com.apple.android.music.mediaapi.models.internals.Relationship r8, com.apple.android.music.F0 r9, com.airbnb.epoxy.AbstractC3235l.a r10, android.view.View r11, int r12) {
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r10 = "nearby-upcoming-concerts"
            boolean r10 = kotlin.jvm.internal.l.c(r6, r10)
            if (r10 != 0) goto L2c
            java.lang.String r10 = "all-upcoming-concerts"
            boolean r10 = kotlin.jvm.internal.l.c(r6, r10)
            if (r10 == 0) goto L16
            goto L2c
        L16:
            java.lang.String r10 = "top-songs"
            boolean r10 = kotlin.jvm.internal.l.c(r6, r10)
            java.lang.String r12 = "intent_key_is_from_top_songs"
            r9.putBoolean(r12, r10)
            com.apple.android.music.common.t0 r7 = r7.getProfilePageViewController()
            kotlin.jvm.internal.l.d(r11)
            r7.B0(r8, r11, r6, r9)
            return
        L2c:
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r7.getCurrentData()
            java.lang.String r6 = r6.getId()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r8 = "adamId"
            r2.putString(r8, r6)
            kotlin.jvm.internal.l.d(r11)
            O4.w r0 = O4.Q.a(r11)
            r3 = 0
            r4 = 0
            r1 = 2131362055(0x7f0a0107, float:1.834388E38)
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            android.content.Context r6 = r7.ctx
            com.apple.android.music.common.t0 r7 = r7.getProfilePageViewController()
            r8 = 0
            r9 = 0
            java.util.ArrayList r7 = r7.L(r9, r8)
            java.lang.String r9 = "seeAll"
            com.apple.android.music.metrics.b.K(r6, r8, r9, r7)
            return
    }

    private static final void addViewHeader$lambda$13$lambda$9(java.lang.String r0, com.apple.android.music.profiles.BaseProfileEpoxyController r1, com.apple.android.music.F0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            r2 = 0
            if (r3 == 0) goto L6
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto L7
        L6:
            r3 = r2
        L7:
            boolean r4 = r3 instanceof p338q8.AbstractC6147ua
            if (r4 == 0) goto Le
            r2 = r3
            q8.ua r2 = (p338q8.AbstractC6147ua) r2
        Le:
            if (r2 == 0) goto L22
            java.lang.String r3 = "similar-artists"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 == 0) goto L22
            java.lang.String r0 = "headerSectionLinked"
            android.widget.LinearLayout r2 = r2.f73638X
            kotlin.jvm.internal.l.f(r2, r0)
            r1.adjustForSimilarArtistHeader(r2)
        L22:
            return
    }

    private final void adjustForSimilarArtistHeader(android.view.View r2) {
            r1 = this;
            android.content.Context r1 = r1.ctx
            r0 = 2131100656(0x7f0603f0, float:1.78137E38)
            int r1 = r1.getColor(r0)
            r2.setBackgroundColor(r1)
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.C3775m0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            addLargeListD3BindingModel$lambda$33(r0, r1, r2, r3, r4, r5)
            return
    }

    private final int bottomPadding(java.lang.String r3) {
            r2 = this;
            int r0 = r3.hashCode()
            r1 = 2131166659(0x7f0705c3, float:1.794757E38)
            switch(r0) {
                case -1653939864: goto L8e;
                case -1503697309: goto L85;
                case -1313771642: goto L7c;
                case 308521336: goto L73;
                case 352733998: goto L6a;
                case 410890120: goto L61;
                case 672642048: goto L58;
                case 832546307: goto L4f;
                case 887466026: goto L46;
                case 1310418917: goto L3d;
                case 1353476322: goto L34;
                case 1401299905: goto L2a;
                case 1814380409: goto L20;
                case 2041224706: goto L16;
                case 2094531883: goto Lc;
                default: goto La;
            }
        La:
            goto L96
        Lc:
            java.lang.String r0 = "singles"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L16:
            java.lang.String r0 = "featured-playlists"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L20:
            java.lang.String r0 = "more-to-see"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L2a:
            java.lang.String r0 = "latest-release"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L34:
            java.lang.String r0 = "full-albums"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L3d:
            java.lang.String r0 = "live-albums"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L96
            goto La1
        L46:
            java.lang.String r0 = "similar-artists"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L4f:
            java.lang.String r0 = "appears-on-albums"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L58:
            java.lang.String r0 = "music-videos"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L61:
            java.lang.String r0 = "more-to-hear"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L6a:
            java.lang.String r0 = "compilation-albums"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L73:
            java.lang.String r0 = "top-music-videos"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L7c:
            java.lang.String r0 = "top-songs"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L85:
            java.lang.String r0 = "featured-albums"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
            goto L96
        L8e:
            java.lang.String r0 = "featured-release"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto La1
        L96:
            android.content.Context r2 = r2.ctx
            android.content.res.Resources r2 = r2.getResources()
            int r2 = r2.getDimensionPixelSize(r1)
            return r2
        La1:
            android.content.Context r2 = r2.ctx
            android.content.res.Resources r2 = r2.getResources()
            int r2 = r2.getDimensionPixelSize(r1)
            return r2
    }

    public static /* synthetic */ void c(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.N r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            addConcertModel$lambda$5(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void configureHeaderImpressions$default(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.internals.Relationship r2, int r3, java.lang.String r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto Lb
            r5 = r5 & 8
            if (r5 == 0) goto L7
            r4 = 0
        L7:
            r0.configureHeaderImpressions(r1, r2, r3, r4)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: configureHeaderImpressions"
            r0.<init>(r1)
            throw r0
    }

    private final void configureImpressions(java.lang.String r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r2 = this;
            int r0 = r3.hashCode()
            java.lang.String r1 = "GridItem"
            switch(r0) {
                case -1653939864: goto L28;
                case -621458748: goto L1c;
                case 490624210: goto L13;
                case 1401299905: goto La;
                default: goto L9;
            }
        L9:
            goto L30
        La:
            java.lang.String r0 = "latest-release"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L32
            goto L30
        L13:
            java.lang.String r0 = "latest-releases"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L30
            goto L25
        L1c:
            java.lang.String r0 = "top-releases"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L25
            goto L30
        L25:
            java.lang.String r1 = "shelf"
            goto L32
        L28:
            java.lang.String r0 = "featured-release"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L32
        L30:
            java.lang.String r1 = "ShelfItem"
        L32:
            N8.c$b r3 = new N8.c$b
            r3.<init>()
            java.lang.String r0 = r4.getId()
            r3.f13233a = r0
            r3.f13234b = r1
            N8.c$c r0 = N8.c.Companion
            int r1 = r4.getContentType()
            r0.getClass()
            java.lang.String r0 = N8.c.C0128c.a(r1)
            r3.f13235c = r0
            java.lang.String r0 = r4.getKind()
            r3.f13241i = r0
            long r0 = java.lang.System.currentTimeMillis()
            r3.b(r0)
            java.lang.String r4 = r4.getTitle()
            r3.f13240h = r4
            r4 = 0
            r3.f13244m = r4
            r3.l = r4
            N8.d r2 = r2.impressionLogger
            if (r2 == 0) goto L72
            N8.c r3 = r3.a()
            r4 = 0
            r2.h(r3, r4)
        L72:
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, int r4, com.apple.android.music.v1 r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            addSwipingGridACatalogOnlyModel$lambda$39(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, int r4, com.apple.android.music.s1 r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            addSwipingChartItemA2$lambda$23(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void f(java.lang.String r0, com.apple.android.music.profiles.BaseProfileEpoxyController r1, com.apple.android.music.F0 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            addViewHeader$lambda$13$lambda$11(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void g(java.lang.String r0, com.apple.android.music.profiles.BaseProfileEpoxyController r1, p054c8.a r2, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r3, int r4) {
            addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$15(r0, r1, r2, r3, r4)
            return
    }

    private final java.util.Map<java.lang.String, java.lang.Object> getActionDetails(java.lang.String r1) {
            r0 = this;
            if (r1 == 0) goto L9
            java.lang.String r0 = "sectionName"
            java.util.Map r0 = F9.d.a(r0, r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    private final com.apple.android.music.mediaapi.models.internals.Relationship getConcertItemsToDisplay(com.apple.android.music.mediaapi.models.internals.Relationship r17) {
            r16 = this;
            int r0 = r16.getMaxConcertDisplayCount()
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r17.getEntities()
            r2 = 0
            if (r1 == 0) goto Ld
            int r1 = r1.length
            goto Le
        Ld:
            r1 = r2
        Le:
            int r0 = java.lang.Math.min(r1, r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = new com.apple.android.music.mediaapi.models.internals.Relationship
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r17.getEntities()
            if (r1 == 0) goto L68
            if (r0 < 0) goto L56
            if (r0 != 0) goto L21
            bi.x r0 = p042bi.x.f36258a
            goto L4a
        L21:
            int r4 = r1.length
            if (r0 < r4) goto L29
            java.util.List r0 = p042bi.n.m0(r1)
            goto L4a
        L29:
            r4 = 1
            if (r0 != r4) goto L33
            r0 = r1[r2]
            java.util.List r0 = Bd.c.l(r0)
            goto L4a
        L33:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r0)
            int r6 = r1.length
            r7 = r2
            r8 = r7
        L3b:
            if (r7 >= r6) goto L49
            r9 = r1[r7]
            r5.add(r9)
            int r8 = r8 + r4
            if (r8 != r0) goto L46
            goto L49
        L46:
            int r7 = r7 + 1
            goto L3b
        L49:
            r0 = r5
        L4a:
            java.util.Collection r0 = (java.util.Collection) r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r2]
            java.lang.Object[] r0 = r0.toArray(r1)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
        L54:
            r9 = r0
            goto L6a
        L56:
            java.lang.String r1 = "Requested element count "
            java.lang.String r2 = " is less than zero."
            java.lang.String r0 = J3.C1358q.d(r0, r1, r2)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L68:
            r0 = 0
            goto L54
        L6a:
            r14 = 991(0x3df, float:1.389E-42)
            r15 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r3
    }

    private final int getMaxConcertDisplayCount() {
            r2 = this;
            android.content.Context r0 = r2.ctx
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r0 = r0.getBoolean(r1)
            if (r0 == 0) goto L1f
            android.content.Context r2 = r2.ctx
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131427454(0x7f0b007e, float:1.8476525E38)
            int r2 = r2.getInteger(r0)
            int r2 = r2 * 4
            return r2
        L1f:
            r2 = 5
            return r2
    }

    private final java.util.Map<java.lang.String, java.lang.Object> getParentLocationMetrics(java.lang.String r3, int r4) {
            r2 = this;
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r0 = "locationPosition"
            r4.<init>(r0, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r0 = "name"
            r2.<init>(r0, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r0 = "locationType"
            java.lang.String r1 = "shelf"
            r3.<init>(r0, r1)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r4, r2, r3}
            java.util.Map r2 = p042bi.H.s(r2)
            return r2
    }

    private final int getPeek(java.lang.String r3, int r4) {
            r2 = this;
            int r0 = r3.hashCode()
            r1 = -1313771642(0xffffffffb1b16f86, float:-5.1640567E-9)
            if (r0 == r1) goto L27
            r1 = -1252115376(0xffffffffb55e3c50, float:-8.278921E-7)
            if (r0 == r1) goto L1d
            r1 = -218577166(0xfffffffff2f8c6f2, float:-9.8550774E30)
            if (r0 == r1) goto L14
            goto L2f
        L14:
            java.lang.String r0 = "all-upcoming-concerts"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L26
            goto L2f
        L1d:
            java.lang.String r0 = "nearby-upcoming-concerts"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L26
            goto L2f
        L26:
            return r4
        L27:
            java.lang.String r4 = "top-songs"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L32
        L2f:
            int r2 = r2.peek
            return r2
        L32:
            android.content.Context r3 = r2.ctx
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131165588(0x7f070194, float:1.7945397E38)
            int r3 = r3.getDimensionPixelSize(r4)
            int r2 = r2.peek
            int r2 = r2 + r3
            return r2
    }

    private final Z6.f getTopSongsDataSource() {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getCurrentData()
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.Artist
            r1 = 0
            if (r0 == 0) goto Lc
            com.apple.android.music.mediaapi.models.Artist r2 = (com.apple.android.music.mediaapi.models.Artist) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L2b
            java.util.Map r2 = r2.getViews()
            if (r2 == 0) goto L2b
            java.lang.String r0 = "top-songs"
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L2b
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L2b
            p7.a r0 = new p7.a
            r0.<init>(r2, r1, r1)
            return r0
        L2b:
            return r1
    }

    private final java.lang.String getVideoDuration(java.lang.Long r4) {
            r3 = this;
            if (r4 == 0) goto L15
            long r3 = r4.longValue()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 1000(0x3e8, float:1.401E-42)
            long r1 = (long) r1
            long r3 = r3 / r1
            int r3 = (int) r3
            java.lang.String r3 = Bj.a.d(r3, r0)
            return r3
        L15:
            r3 = 0
            return r3
    }

    public static /* synthetic */ void h(java.lang.String r0, com.apple.android.music.profiles.BaseProfileEpoxyController r1, com.apple.android.music.mediaapi.models.internals.Relationship r2, com.apple.android.music.F0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, android.view.View r5, int r6) {
            addViewHeader$lambda$13$lambda$7(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private final boolean hasMoreConcertsThanDisplayLimit(com.apple.android.music.mediaapi.models.internals.Relationship r2) {
            r1 = this;
            int r1 = r1.getMaxConcertDisplayCount()
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            r0 = 0
            if (r2 == 0) goto Ld
            int r2 = r2.length
            goto Le
        Ld:
            r2 = r0
        Le:
            if (r2 <= r1) goto L12
            r1 = 1
            return r1
        L12:
            return r0
    }

    public static /* synthetic */ void i(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.internals.Relationship r2, int r3, java.lang.String r4, com.apple.android.music.F0 r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            addViewHeader$lambda$13$lambda$12(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private final boolean isChevronVisible(java.lang.String r4, com.apple.android.music.mediaapi.models.internals.Relationship r5) {
            r3 = this;
            int r0 = r4.hashCode()
            r1 = 0
            r2 = 1
            switch(r0) {
                case -1653939864: goto Lb1;
                case -1503697309: goto La8;
                case -1313771642: goto L9f;
                case -1252115376: goto L91;
                case -621458748: goto L88;
                case -218577166: goto L7f;
                case 308521336: goto L76;
                case 352733998: goto L6d;
                case 410890120: goto L64;
                case 490624210: goto L5b;
                case 672642048: goto L52;
                case 832546307: goto L48;
                case 887466026: goto L3d;
                case 1310418917: goto L33;
                case 1353476322: goto L29;
                case 1814380409: goto L1f;
                case 2041224706: goto L15;
                case 2094531883: goto Lb;
                default: goto L9;
            }
        L9:
            goto Lb9
        Lb:
            java.lang.String r3 = "singles"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L15:
            java.lang.String r3 = "featured-playlists"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L1f:
            java.lang.String r3 = "more-to-see"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L29:
            java.lang.String r3 = "full-albums"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L33:
            java.lang.String r3 = "live-albums"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto Lb9
            goto Lc9
        L3d:
            java.lang.String r3 = "similar-artists"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L47
            goto Lb9
        L47:
            return r1
        L48:
            java.lang.String r3 = "appears-on-albums"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L52:
            java.lang.String r3 = "music-videos"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L5b:
            java.lang.String r3 = "latest-releases"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L64:
            java.lang.String r3 = "more-to-hear"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L6d:
            java.lang.String r3 = "compilation-albums"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L76:
            java.lang.String r3 = "top-music-videos"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L7f:
            java.lang.String r0 = "all-upcoming-concerts"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L9a
            goto Lb9
        L88:
            java.lang.String r3 = "top-releases"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        L91:
            java.lang.String r0 = "nearby-upcoming-concerts"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L9a
            goto Lb9
        L9a:
            boolean r3 = r3.hasMoreConcertsThanDisplayLimit(r5)
            return r3
        L9f:
            java.lang.String r3 = "top-songs"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        La8:
            java.lang.String r3 = "featured-albums"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
            goto Lb9
        Lb1:
            java.lang.String r3 = "featured-release"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto Lc9
        Lb9:
            java.lang.String r3 = r5.getNext()
            if (r3 == 0) goto Lc5
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto Lc6
        Lc5:
            r1 = r2
        Lc6:
            r3 = r1 ^ 1
            return r3
        Lc9:
            java.lang.String r3 = r5.getNext()
            if (r3 == 0) goto Ld5
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto Ld6
        Ld5:
            r1 = r2
        Ld6:
            r3 = r1 ^ 1
            return r3
    }

    private final boolean isItemInEditSession(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.util.Set<java.lang.String> r0 = r2.selectedItemIds
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r1 = r3.getId()
            boolean r0 = p042bi.v.T(r0, r1)
            r1 = 1
            if (r0 == 0) goto L10
            goto L1a
        L10:
            J9.a r2 = r2.editSession
            if (r2 == 0) goto L1b
            boolean r2 = r2.f(r3)
            if (r2 != r1) goto L1b
        L1a:
            return r1
        L1b:
            r2 = 0
            return r2
    }

    public static /* synthetic */ void j(com.apple.android.music.profiles.BaseProfileEpoxyController r0, android.view.View r1) {
            addLargeListD3BindingModel$lambda$28$lambda$27$lambda$26(r0, r1)
            return
    }

    public static /* synthetic */ void k(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.m1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            addStackedGridFVideoBindingModel$lambda$37(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void l(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.C3250a0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            addFeatureBindingModel$lambda$46(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void m(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, int r4, com.apple.android.music.C3250a0 r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            addFeatureBindingModel$lambda$45(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void n(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.profiles.BaseProfileEpoxyController r1, android.view.View r2) {
            addSwipingChartItemA2$lambda$23$lambda$22$lambda$20(r0, r1, r2)
            return
    }

    public static /* synthetic */ void o(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, int r2, java.lang.String r3, com.apple.android.music.mediaapi.models.MediaEntity r4, int r5, android.view.View r6) {
            setOnClickListeners$lambda$48(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private final void onConcertHeaderClicked(android.view.View r7, java.lang.String r8) {
            r6 = this;
            java.lang.String r6 = "intent_key_path"
            android.os.Bundle r2 = F9.g.d(r6, r8)
            O4.w r0 = Hj.d.b(r7)
            r3 = 0
            r4 = 0
            r1 = 2131362055(0x7f0a0107, float:1.834388E38)
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void p(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, int r4, com.apple.android.music.N r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            addConcertModel$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private static final com.apple.android.music.common.C3492t0 profilePageViewController_delegate$lambda$0(com.apple.android.music.profiles.BaseProfileEpoxyController r2) {
            J9.a r0 = r2.editSession
            java.util.Objects.toString(r0)
            android.content.Context r0 = r2.ctx
            com.apple.android.music.common.t0 r0 = r2.getViewController(r0)
            J9.a r1 = r2.editSession
            if (r1 == 0) goto L12
            r0.f41695b = r1
            goto L15
        L12:
            r0.getClass()
        L15:
            int r2 = r2.numOfFragmentsToPop
            r0.f41705y = r2
            return r0
    }

    public static /* synthetic */ void q(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.y1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            addSwipingGridBBindingModel$lambda$43(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void r(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, java.lang.String r4, int r5, com.apple.android.music.C3775m0 r6, com.airbnb.epoxy.AbstractC3235l.a r7, int r8) {
            addLargeListD3BindingModel$lambda$32(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static /* synthetic */ void s(p054c8.a r0, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r1) {
            addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$16(r0, r1)
            return
    }

    private final void setOnClickListeners(java.lang.String r9, android.view.View r10, com.apple.android.music.mediaapi.models.MediaEntity r11, int r12, java.lang.String r13, int r14) {
            r8 = this;
            com.apple.android.music.profiles.r r0 = new com.apple.android.music.profiles.r
            r4 = r8
            r6 = r9
            r3 = r11
            r2 = r12
            r5 = r13
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r6 = r2
            r2 = r4
            r10.setOnClickListener(r0)
            r4 = r1
            com.apple.android.music.profiles.s r1 = new com.apple.android.music.profiles.s
            r7 = r5
            r5 = r3
            r3 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r10.setOnLongClickListener(r1)
            return
    }

    private static final void setOnClickListeners$lambda$48(com.apple.android.music.profiles.BaseProfileEpoxyController r6, java.lang.String r7, int r8, java.lang.String r9, com.apple.android.music.mediaapi.models.MediaEntity r10, int r11, android.view.View r12) {
            java.util.Map r8 = r6.getParentLocationMetrics(r7, r8)
            com.apple.android.music.common.t0 r0 = r6.getProfilePageViewController()
            r0.f41698e = r8
            java.lang.String r8 = "top-songs"
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 == 0) goto L5f
            Z6.f r0 = r6.getTopSongsDataSource()
            if (r0 == 0) goto L5e
            com.apple.android.music.model.CollectionItemView r8 = r0.getItemAtIndex(r11)
            com.apple.android.music.common.t0 r9 = r6.getProfilePageViewController()
            java.util.ArrayList r4 = r9.L(r11, r8)
            boolean r8 = r6.isAddMusicMode
            if (r8 != 0) goto L5e
            java.lang.String r8 = "getItemAtIndex(...)"
            if (r7 == 0) goto L4d
            int r9 = r7.length()
            if (r9 != 0) goto L33
            goto L4d
        L33:
            com.apple.android.music.model.CollectionItemView r1 = r0.getItemAtIndex(r11)
            kotlin.jvm.internal.l.f(r1, r8)
            android.content.Context r2 = r6.ctx
            java.lang.String r3 = r6.recommendationId
            android.util.Pair r6 = new android.util.Pair
            java.lang.String r8 = "sectionName"
            r6.<init>(r8, r7)
            android.util.Pair[] r5 = new android.util.Pair[]{r6}
            com.apple.android.music.player.L0.v(r0, r1, r2, r3, r4, r5)
            return
        L4d:
            com.apple.android.music.model.CollectionItemView r1 = r0.getItemAtIndex(r11)
            kotlin.jvm.internal.l.f(r1, r8)
            android.content.Context r2 = r6.ctx
            java.lang.String r3 = r6.recommendationId
            r6 = 0
            android.util.Pair[] r5 = new android.util.Pair[r6]
            com.apple.android.music.player.L0.v(r0, r1, r2, r3, r4, r5)
        L5e:
            return
        L5f:
            com.apple.android.music.common.t0 r8 = r6.getProfilePageViewController()
            java.util.Map r7 = r6.getActionDetails(r7)
            r8.f41699f = r7
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r8 = "KEY_RECOMMENDATION_ID"
            java.lang.String r9 = r6.recommendationId
            r7.putString(r8, r9)
            com.apple.android.music.common.t0 r6 = r6.getProfilePageViewController()
            kotlin.jvm.internal.l.d(r12)
            r6.j(r10, r12, r11, r7)
            return
    }

    private static final boolean setOnClickListeners$lambda$49(com.apple.android.music.profiles.BaseProfileEpoxyController r1, java.lang.String r2, int r3, com.apple.android.music.mediaapi.models.MediaEntity r4, int r5, android.view.View r6) {
            java.util.Map r2 = r1.getParentLocationMetrics(r2, r3)
            com.apple.android.music.common.t0 r3 = r1.getProfilePageViewController()
            r3.f41698e = r2
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "KEY_RECOMMENDATION_ID"
            java.lang.String r0 = r1.recommendationId
            r2.putString(r3, r0)
            boolean r3 = r1.isAddMusicMode
            if (r3 != 0) goto L26
            com.apple.android.music.common.t0 r1 = r1.getProfilePageViewController()
            kotlin.jvm.internal.l.d(r6)
            boolean r1 = r1.q(r4, r6, r5, r2)
            return r1
        L26:
            r1 = 0
            return r1
    }

    private final boolean showViewHeader(java.lang.String r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getCurrentData()
            boolean r2 = r2 instanceof com.apple.android.music.mediaapi.models.RecordLabel
            r0 = 1
            if (r2 == 0) goto La
            return r0
        La:
            int r2 = r3.hashCode()
            r1 = -1653939864(0xffffffff9d6ae168, float:-3.1086174E-21)
            if (r2 == r1) goto L30
            r1 = 887466026(0x34e5a82a, float:4.277693E-7)
            if (r2 == r1) goto L27
            r1 = 1401299905(0x538623c1, float:1.152251E12)
            if (r2 == r1) goto L1e
            goto L38
        L1e:
            java.lang.String r2 = "latest-release"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L39
            goto L38
        L27:
            java.lang.String r2 = "similar-artists"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L38
            goto L39
        L30:
            java.lang.String r2 = "featured-release"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L39
        L38:
            return r0
        L39:
            r2 = 0
            return r2
    }

    public static /* synthetic */ com.apple.android.music.common.C3492t0 t(com.apple.android.music.profiles.BaseProfileEpoxyController r0) {
            com.apple.android.music.common.t0 r0 = profilePageViewController_delegate$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ void u(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.profiles.BaseProfileEpoxyController r1, int r2, android.view.View r3) {
            addConcertModel$lambda$4$lambda$3$lambda$2(r0, r1, r2, r3)
            return
    }

    private final void undoSimilarArtistHeaderAdjustments(android.view.View r1) {
            r0 = this;
            r0 = 0
            r1.setBackground(r0)
            return
    }

    public static /* synthetic */ void v(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, int r4, com.apple.android.music.m1 r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            addStackedGridFVideoBindingModel$lambda$36(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void w(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.s1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            addSwipingChartItemA2$lambda$24(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void x(java.lang.String r0, com.apple.android.music.profiles.BaseProfileEpoxyController r1, com.apple.android.music.F0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            addViewHeader$lambda$13$lambda$9(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void y(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.A1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            addLargeListD3BindingModel$lambda$29(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void z(com.apple.android.music.profiles.BaseProfileEpoxyController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, int r4, com.apple.android.music.y1 r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            addSwipingGridBBindingModel$lambda$42(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public void addAboutSection() {
            r0 = this;
            return
    }

    public void buildModels(com.apple.android.music.mediaapi.models.MediaEntity r2, boolean r3, java.util.Set<java.lang.String> r4) {
            r1 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "selectedItemIds"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.setCurrentData(r2)
            r1.setAddMusicMode(r3)
            r1.selectedItemIds = r4
            return
    }

    @Override // com.airbnb.epoxy.Typed3EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.Boolean r2, java.util.Set<java.lang.String> r3) {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.util.Set r3 = (java.util.Set) r3
            r0.buildModels(r1, r2, r3)
            return
    }

    public final void configureAboutImpression() {
            r3 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.currentData
            if (r0 == 0) goto L50
            N8.c$b r0 = new N8.c$b
            r0.<init>()
            java.lang.String r1 = "notes"
            r0.f13233a = r1
            java.lang.String r1 = "shelf"
            r0.f13234b = r1
            N8.c$c r1 = N8.c.Companion
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r3.getCurrentData()
            int r2 = r2.getContentType()
            r1.getClass()
            java.lang.String r1 = N8.c.C0128c.a(r2)
            r0.f13235c = r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.getCurrentData()
            java.lang.String r1 = r1.getKind()
            r0.f13241i = r1
            long r1 = java.lang.System.currentTimeMillis()
            r0.b(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.getCurrentData()
            java.lang.String r1 = r1.getTitle()
            r0.f13240h = r1
            r1 = 0
            r0.f13244m = r1
            r0.l = r1
            N8.d r3 = r3.impressionLogger
            if (r3 == 0) goto L50
            N8.c r0 = r0.a()
            r1 = 0
            r3.h(r0, r1)
        L50:
            return
    }

    public final void configureHeaderImpressions(java.lang.String r4, com.apple.android.music.mediaapi.models.internals.Relationship r5, int r6, java.lang.String r7) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "relationship"
            kotlin.jvm.internal.l.g(r5, r0)
            N8.c$b r0 = new N8.c$b
            r0.<init>()
            r0.f13233a = r4
            java.lang.String r4 = "shelf"
            r0.f13234b = r4
            r0.f13236d = r6
            long r1 = java.lang.System.currentTimeMillis()
            r0.b(r1)
            if (r7 == 0) goto L26
            boolean r4 = Gj.A.Q(r7)
            if (r4 == 0) goto L2a
        L26:
            java.lang.String r7 = r5.getTitle()
        L2a:
            r0.f13240h = r7
            r4 = 0
            r0.f13244m = r4
            r0.l = r4
            N8.d r3 = r3.impressionLogger
            if (r3 == 0) goto L3d
            N8.c r4 = r0.a()
            r5 = 0
            r3.h(r4, r5)
        L3d:
            return
    }

    public final com.apple.android.music.profiles.BaseProfileEpoxyController.b getControllerCallbacks() {
            r0 = this;
            com.apple.android.music.profiles.BaseProfileEpoxyController$b r0 = r0.controllerCallbacks
            return r0
    }

    public final android.content.Context getCtx() {
            r0 = this;
            android.content.Context r0 = r0.ctx
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getCurrentData() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.currentData
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "currentData"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final J9.a getEditSession() {
            r0 = this;
            J9.a r0 = r0.editSession
            return r0
    }

    public final int getFirstConcertShelfEpoxyIndex() {
            r0 = this;
            int r0 = r0.firstConcertShelfEpoxyIndex
            return r0
    }

    public final N8.d getImpressionLogger() {
            r0 = this;
            N8.d r0 = r0.impressionLogger
            return r0
    }

    public final int getNumOfFragmentsToPop() {
            r0 = this;
            int r0 = r0.numOfFragmentsToPop
            return r0
    }

    public final com.apple.android.music.common.C3492t0 getProfilePageViewController() {
            r0 = this;
            ai.k r0 = r0.profilePageViewController$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            return r0
    }

    public final java.lang.String getRecommendationId() {
            r0 = this;
            java.lang.String r0 = r0.recommendationId
            return r0
    }

    public final java.util.Set<java.lang.String> getSelectedItemIds() {
            r0 = this;
            java.util.Set<java.lang.String> r0 = r0.selectedItemIds
            return r0
    }

    public com.apple.android.music.common.C3492t0 getViewController(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.common.t0 r2 = new com.apple.android.music.common.t0
            android.content.Context r1 = r1.ctx
            r0 = 0
            r2.<init>(r1, r0)
            return r2
    }

    public final float getWidthRatio() {
            r0 = this;
            float r0 = r0.widthRatio
            return r0
    }

    public boolean isActionbarOverlay(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    public final boolean isAddMusicMode() {
            r0 = this;
            boolean r0 = r0.isAddMusicMode
            return r0
    }

    @Override // com.apple.android.music.profiles.X
    public void onAddToCurrentlyVisibleIds(java.lang.String r1) {
            r0 = this;
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L7
            r0.b(r1)
        L7:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            N8.d r1 = r1.impressionLogger
            if (r1 == 0) goto Lc
            r1.a(r2)
        Lc:
            com.airbnb.epoxy.M r1 = new com.airbnb.epoxy.M
            r1.<init>()
            r0 = 50
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.f37431k = r0
            r1.a(r2)
            return
    }

    @Override // com.apple.android.music.profiles.X
    public void onConfigureHeaderImpressions(java.lang.String r2, com.apple.android.music.mediaapi.models.internals.Relationship r3, int r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "relationship"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.configureHeaderImpressions(r2, r3, r4, r5)
            return
    }

    @Override // com.apple.android.music.profiles.X
    public void onConfigureImpressions(java.lang.String r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r1 = this;
            java.lang.String r0 = "relationshipKey"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.configureImpressions(r2, r3)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            N8.d r1 = r1.impressionLogger
            if (r1 == 0) goto Lc
            r1.m(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.profiles.X
    public void onLogItemDurationOnScreen(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r2, r0)
            N8.d r1 = r1.impressionLogger
            if (r1 == 0) goto Ld
            r0 = 0
            r1.i(r2, r0)
        Ld:
            return
    }

    @Override // com.apple.android.music.profiles.X
    public void onLogItemDurationOnScreenById(java.lang.String r1) {
            r0 = this;
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L7
            r0.j(r1)
        L7:
            return
    }

    public final void onOptionSelectedToolbar(int r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r2 = this;
            if (r4 == 0) goto L17
            r0 = 2131361921(0x7f0a0081, float:1.8343608E38)
            if (r3 != r0) goto L17
            com.apple.android.music.common.t0 r3 = r2.getProfilePageViewController()
            android.view.View r0 = new android.view.View
            android.content.Context r2 = r2.ctx
            r0.<init>(r2)
            r2 = 0
            r1 = 0
            r3.q(r4, r0, r2, r1)
        L17:
            return
    }

    @Override // com.apple.android.music.profiles.X
    public void onRemoveFromCurrentlyVisibleIds(java.lang.String r1) {
            r0 = this;
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L7
            r0.l(r1)
        L7:
            return
    }

    public void onTitleScrolled(int r1, float r2) {
            r0 = this;
            return
    }

    public final void populateViews(java.lang.String r26, com.apple.android.music.mediaapi.models.internals.Relationship r27, int r28) {
            r25 = this;
            r0 = r25
            r8 = r26
            r9 = r27
            r10 = 6
            r11 = 0
            r12 = 1
            java.lang.String r1 = "key"
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "relationship"
            kotlin.jvm.internal.l.g(r9, r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r9.getAttributes()
            if (r1 == 0) goto L1c
            r1.getName()
        L1c:
            android.content.Context r1 = r0.ctx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131034114(0x7f050002, float:1.7678736E38)
            boolean r1 = r1.getBoolean(r2)
            if (r1 == 0) goto L31
            boolean r1 = r0.isAddMusicMode
            if (r1 != 0) goto L31
            r7 = r12
            goto L32
        L31:
            r7 = r11
        L32:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getCurrentData()
            boolean r13 = r1 instanceof com.apple.android.music.mediaapi.models.Artist
            java.lang.String r15 = "top-songs"
            java.lang.String r1 = "featured-release"
            java.lang.String r2 = "latest-release"
            if (r7 == 0) goto L33a
            if (r13 == 0) goto L33a
            boolean r3 = r8.equals(r2)
            if (r3 != 0) goto L4e
            boolean r3 = r8.equals(r1)
            if (r3 == 0) goto L52
        L4e:
            r3 = r8
            r5 = r9
            goto L341
        L52:
            boolean r3 = r8.equals(r15)
            if (r3 == 0) goto L33a
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = r0.latestReleaseRelationship
            if (r3 == 0) goto L33a
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto L33a
            int r3 = r3.length
            if (r3 != 0) goto L67
            r3 = r12
            goto L68
        L67:
            r3 = r11
        L68:
            r3 = r3 ^ r12
            if (r3 != r12) goto L33a
            java.lang.String r3 = r0.latestReleaseKey
            if (r3 == 0) goto L33a
            int r3 = r3.length()
            if (r3 <= 0) goto L33a
            com.apple.android.music.profiles.c0 r13 = new com.apple.android.music.profiles.c0
            android.content.Context r7 = r0.ctx
            com.apple.android.music.profiles.BaseProfileEpoxyController$c r4 = new com.apple.android.music.profiles.BaseProfileEpoxyController$c
            java.lang.String r5 = "setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V"
            r6 = 0
            r1 = 6
            java.lang.Class<com.apple.android.music.profiles.BaseProfileEpoxyController> r3 = com.apple.android.music.profiles.BaseProfileEpoxyController.class
            r0 = r4
            java.lang.String r4 = "setOnClickListeners"
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r4 = r0
            r0 = r2
            java.lang.String r1 = r0.latestReleaseKey
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = r0.latestReleaseRelationship
            com.apple.android.music.common.t0 r6 = r0.getProfilePageViewController()
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r7, r2)
            java.lang.String r2 = "profilePageViewController"
            kotlin.jvm.internal.l.g(r6, r2)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            if (r5 == 0) goto Lad
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r5.getEntities()
            if (r3 == 0) goto Lad
            r3 = r3[r11]
            goto Lae
        Lad:
            r3 = 0
        Lae:
            com.apple.android.music.F0 r2 = new com.apple.android.music.F0
            r2.<init>()
            r2.p(r1)
            r16 = r11
            android.text.SpannableString r11 = new android.text.SpannableString
            if (r5 == 0) goto Lc3
            java.lang.String r17 = r5.getTitle()
            r14 = r17
            goto Lc4
        Lc3:
            r14 = 0
        Lc4:
            r11.<init>(r14)
            r2.t()
            r2.f37984y = r11
            X8.N r11 = new X8.N
            r11.<init>(r1, r5, r0)
            r2.t()
            r2.f37983x = r11
            r15.add(r2)
            com.apple.android.music.A1 r11 = new com.apple.android.music.A1
            r11.<init>()
            if (r3 == 0) goto Le5
            java.lang.String r2 = r3.getId()
            goto Le6
        Le5:
            r2 = 0
        Le6:
            java.lang.CharSequence[] r14 = new java.lang.CharSequence[r12]
            r14[r16] = r2
            r11.q(r1, r14)
            if (r3 == 0) goto Lf6
            ai.t r2 = p223ka.d.f62653a
            java.lang.String r2 = ka.d.a.e(r7, r3)
            goto Lf7
        Lf6:
            r2 = 0
        Lf7:
            r11.t()
            r11.f37856y = r2
            if (r3 == 0) goto L103
            java.lang.String r2 = r3.getTitle()
            goto L104
        L103:
            r2 = 0
        L104:
            r11.t()
            r11.f37847H = r2
            if (r3 == 0) goto L113
            boolean r2 = r3.isExplicit()
            if (r2 != r12) goto L113
            r2 = r12
            goto L115
        L113:
            r2 = r16
        L115:
            r11.t()
            r11.f37853V = r2
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r3)
            r11.t()
            r11.f37852U = r2
            if (r3 == 0) goto L12c
            ai.t r2 = p223ka.d.f62653a
            java.lang.String r2 = ka.d.a.i(r7, r3)
            goto L12d
        L12c:
            r2 = 0
        L12d:
            r11.t()
            r11.f37848L = r2
            if (r3 == 0) goto L139
            java.lang.String r2 = r3.getImageUrl()
            goto L13a
        L139:
            r2 = 0
        L13a:
            r11.t()
            r11.f37849M = r2
            if (r3 == 0) goto L146
            java.lang.String r2 = r3.getArtworkBGColor()
            goto L147
        L146:
            r2 = 0
        L147:
            r11.t()
            r11.f37850Q = r2
            r11.t()
            r2 = 100
            r11.f37851T = r2
            com.apple.android.music.profiles.Y r0 = new com.apple.android.music.profiles.Y
            r2 = r7
            r7 = r6
            r6 = r2
            r2 = r3
            r3 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r24 = r3
            r3 = r0
            r0 = r24
            r24 = r7
            r7 = r6
            r6 = r24
            r11.t()
            r11.f37854k = r3
            J3.G r3 = new J3.G
            r3.<init>(r10)
            r11.t()
            r11.l = r3
            com.apple.android.music.profiles.Z r3 = new com.apple.android.music.profiles.Z
            r3.<init>(r2, r0, r1)
            r11.t()
            r11.f37855x = r3
            r15.add(r11)
            com.apple.android.music.F0 r1 = new com.apple.android.music.F0
            r1.<init>()
            r1.p(r8)
            java.lang.String r2 = r9.getNext()
            if (r2 == 0) goto L19c
            boolean r2 = Gj.A.Q(r2)
            if (r2 == 0) goto L199
            goto L19c
        L199:
            r2 = r16
            goto L19d
        L19c:
            r2 = r12
        L19d:
            if (r2 != 0) goto L1aa
            ai.t r3 = p223ka.d.f62653a
            java.lang.String r3 = r9.getTitle()
            android.text.SpannableString r3 = ka.d.a.j(r7, r3)
            goto L1b3
        L1aa:
            android.text.SpannableString r3 = new android.text.SpannableString
            java.lang.String r5 = r9.getTitle()
            r3.<init>(r5)
        L1b3:
            r1.t()
            r1.f37984y = r3
            android.content.res.Resources r3 = r7.getResources()
            r5 = 2131165588(0x7f070194, float:1.7945397E38)
            float r3 = r3.getDimension(r5)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r1.t()
            r1.f37976M = r3
            if (r2 != 0) goto L1dd
            com.apple.android.music.profiles.e r2 = new com.apple.android.music.profiles.e
            r2.<init>(r6, r9, r8)
            r1.t()
            com.airbnb.epoxy.q0 r3 = new com.airbnb.epoxy.q0
            r3.<init>(r2)
            r1.f37981W = r3
        L1dd:
            com.apple.android.music.profiles.a0 r2 = new com.apple.android.music.profiles.a0
            r2.<init>(r9, r0, r8)
            r1.t()
            r1.f37983x = r2
            r15.add(r1)
            android.content.res.Resources r1 = r7.getResources()
            r2 = 2131427456(0x7f0b0080, float:1.8476529E38)
            int r11 = r1.getInteger(r2)
            android.content.res.Resources r1 = r7.getResources()
            r2 = 2131427455(0x7f0b007f, float:1.8476527E38)
            int r14 = r1.getInteger(r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r9.getEntities()
            if (r2 == 0) goto L2e0
            int r3 = r2.length
            r5 = r16
            r18 = r5
        L210:
            if (r5 >= r3) goto L2e0
            r19 = r3
            r3 = r2[r5]
            int r20 = r18 + 1
            com.apple.android.music.download.controller.a r21 = com.apple.android.music.download.controller.a.f43025a
            r21.getClass()
            int r10 = com.apple.android.music.download.controller.a.i(r3)
            com.apple.android.music.s1 r12 = new com.apple.android.music.s1
            r12.<init>()
            java.lang.String r23 = r3.getId()
            r28 = r1
            r0 = 1
            java.lang.CharSequence[] r1 = new java.lang.CharSequence[r0]
            r1[r16] = r23
            r12.q(r8, r1)
            java.lang.String r0 = r3.getTitle()
            r12.t()
            r12.f48704L = r0
            boolean r0 = r3.isExplicit()
            r12.t()
            r12.f48715b0 = r0
            boolean r0 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r3)
            r12.t()
            r12.f48714a0 = r0
            ai.t r0 = p223ka.d.f62653a
            java.lang.String r0 = ka.d.a.k(r3)
            r12.t()
            r12.f48706Q = r0
            java.lang.String r0 = r3.getImageUrl()
            r12.t()
            r12.f48718x = r0
            java.lang.String r0 = r3.getArtworkBGColor()
            r12.t()
            r12.f48719y = r0
            r12.t()
            r0 = 1
            r12.f48712Y = r0
            int r0 = r3.getContentType()
            r12.t()
            r12.f48707T = r0
            r12.t()
            r12.f48709V = r10
            java.lang.Long r0 = r3.getPersistentId()
            if (r0 == 0) goto L28b
            long r0 = r0.longValue()
            goto L28d
        L28b:
            r0 = 0
        L28d:
            r12.t()
            r12.f48711X = r0
            float r0 = r3.getImageAspectRatio()
            r12.t()
            r12.f48708U = r0
            int r18 = r18 % r11
            java.lang.Integer r0 = java.lang.Integer.valueOf(r18)
            r12.t()
            r12.f48705M = r0
            com.apple.android.music.profiles.b0 r0 = new com.apple.android.music.profiles.b0
            r1 = r25
            r10 = r5
            r5 = r9
            r9 = r2
            r2 = r8
            r8 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r24 = r2
            r2 = r0
            r0 = r1
            r1 = r3
            r3 = r24
            r12.t()
            r12.f48717k = r2
            com.apple.android.music.profiles.g r2 = new com.apple.android.music.profiles.g
            r28 = r4
            r4 = 1
            r2.<init>(r0, r3, r1, r4)
            r12.t()
            r12.l = r2
            r8.add(r12)
            int r1 = r10 + 1
            r12 = r4
            r2 = r9
            r18 = r20
            r10 = 6
            r4 = r28
            r9 = r5
            r5 = r1
            r1 = r8
            r8 = r3
            r3 = r19
            goto L210
        L2e0:
            r8 = r1
            android.content.res.Resources r1 = r7.getResources()
            r2 = 2131165486(0x7f07012e, float:1.794519E38)
            int r1 = r1.getDimensionPixelSize(r2)
            c8.a r2 = new c8.a
            r2.<init>()
            java.lang.String r3 = "latestReleaseAndTopSongsModels"
            r2.p(r3)
            java.util.BitSet r3 = r2.f36616k
            r4 = 10
            r3.set(r4)
            r2.t()
            r2.f36615W = r8
            r4 = 3
            r3.set(r4)
            r2.t()
            r2.f36611Q = r11
            float r4 = (float) r14
            r8 = 5
            r3.set(r8)
            r5 = 6
            r3.clear(r5)
            r2.t()
            r2.f36612T = r4
            r2.t()
            r2.f36610M = r1
            com.airbnb.epoxy.Carousel$b r6 = new com.airbnb.epoxy.Carousel$b
            r10 = 0
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r2.K(r6)
            r15.add(r2)
            r13.<init>(r15)
            java.lang.String r1 = "latestReleaseAndTopSongsSection"
            r13.p(r1)
            r0.add(r13)
            return
        L33a:
            r3 = r8
            r5 = r9
            r16 = r11
            r4 = r12
            r8 = 5
            goto L346
        L341:
            r0.latestReleaseKey = r3
            r0.latestReleaseRelationship = r5
            return
        L346:
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r5.getEntities()
            if (r6 == 0) goto L5bc
            int r6 = r6.length
            if (r6 != 0) goto L351
            r6 = r4
            goto L353
        L351:
            r6 = r16
        L353:
            java.lang.String r9 = "similar-artists"
            if (r6 != 0) goto L5b2
            boolean r6 = r25.showViewHeader(r26)
            java.lang.String r10 = "playlists"
            if (r6 == 0) goto L373
            boolean r6 = r3.equals(r10)
            if (r6 == 0) goto L379
            android.content.Context r6 = r0.ctx
            r11 = 2132019212(0x7f14080c, float:1.9676753E38)
            java.lang.String r6 = r6.getString(r11)
            r11 = r28
            r0.addViewHeader(r3, r5, r11, r6)
        L373:
            r11 = r1
            r12 = r2
            r1 = r3
            r22 = r4
            goto L38b
        L379:
            r11 = r28
            r6 = 0
            r22 = r4
            r4 = 0
            r5 = 8
            r12 = r11
            r11 = r1
            r1 = r3
            r3 = r12
            r12 = r2
            r2 = r27
            addViewHeader$default(r0, r1, r2, r3, r4, r5, r6)
        L38b:
            r27.getTitle()
            int r0 = r1.hashCode()
            r2 = 2131427454(0x7f0b007e, float:1.8476525E38)
            switch(r0) {
                case -1865828127: goto L58d;
                case -1653939864: goto L53e;
                case -1503697309: goto L513;
                case -1494907708: goto L507;
                case -1313771642: goto L4e1;
                case -1252115376: goto L49b;
                case -621458748: goto L46b;
                case -218577166: goto L45c;
                case 308521336: goto L450;
                case 352733998: goto L438;
                case 410890120: goto L42c;
                case 490624210: goto L420;
                case 672642048: goto L414;
                case 832546307: goto L408;
                case 887466026: goto L3d8;
                case 1310418917: goto L3cf;
                case 1353476322: goto L3c6;
                case 1401299905: goto L3bb;
                case 1814380409: goto L3b2;
                case 2041224706: goto L3a9;
                case 2094531883: goto L39c;
                default: goto L398;
            }
        L398:
            r0 = r25
            goto L595
        L39c:
            java.lang.String r0 = "singles"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3a5
            goto L398
        L3a5:
            r0 = r25
            goto L444
        L3a9:
            java.lang.String r0 = "featured-playlists"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3a5
            goto L398
        L3b2:
            java.lang.String r0 = "more-to-see"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3a5
            goto L398
        L3bb:
            boolean r0 = r1.equals(r12)
            if (r0 != 0) goto L3c2
            goto L398
        L3c2:
            r0 = r25
            goto L547
        L3c6:
            java.lang.String r0 = "full-albums"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3a5
            goto L398
        L3cf:
            java.lang.String r0 = "live-albums"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L398
            goto L3a5
        L3d8:
            boolean r0 = r1.equals(r9)
            if (r0 != 0) goto L3df
            goto L398
        L3df:
            r25.addAboutSection()
            r6 = 0
            r4 = 0
            r5 = 8
            r0 = r25
            r2 = r27
            r3 = r28
            addViewHeader$default(r0, r1, r2, r3, r4, r5, r6)
            android.content.Context r1 = r0.ctx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131427361(0x7f0b0021, float:1.8476336E38)
            int r1 = r1.getInteger(r2)
            float r3 = (float) r1
            r4 = 1
            r1 = r26
            r2 = r27
            r5 = r28
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L408:
            r0 = r25
            java.lang.String r2 = "appears-on-albums"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L444
            goto L595
        L414:
            r0 = r25
            java.lang.String r2 = "music-videos"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L444
            goto L595
        L420:
            r0 = r25
            java.lang.String r2 = "latest-releases"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L547
            goto L595
        L42c:
            r0 = r25
            java.lang.String r2 = "more-to-hear"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L444
            goto L595
        L438:
            r0 = r25
            java.lang.String r2 = "compilation-albums"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L444
            goto L595
        L444:
            int r2 = r0.standardSwooshItemCountOnScreen
            float r3 = (float) r2
            r4 = 1
            r2 = r27
            r5 = r28
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L450:
            r0 = r25
            java.lang.String r2 = "top-music-videos"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L51f
            goto L595
        L45c:
            r0 = r25
            java.lang.String r3 = "all-upcoming-concerts"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L468
            goto L595
        L468:
            r5 = r27
            goto L4a9
        L46b:
            r0 = r25
            java.lang.String r2 = "top-releases"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L477
            goto L595
        L477:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.getCurrentData()
            boolean r2 = r2 instanceof com.apple.android.music.mediaapi.models.RecordLabel
            if (r2 == 0) goto L48e
            android.content.Context r2 = r0.ctx
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131427453(0x7f0b007d, float:1.8476523E38)
            int r12 = r2.getInteger(r3)
            r4 = r12
            goto L490
        L48e:
            r4 = r22
        L490:
            int r2 = r0.standardSwooshItemCountOnScreen
            float r3 = (float) r2
            r2 = r27
            r5 = r28
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L49b:
            r0 = r25
            r5 = r27
            java.lang.String r3 = "nearby-upcoming-concerts"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L4a9
            goto L595
        L4a9:
            r5.getTitle()
            android.content.Context r3 = r0.ctx
            android.content.res.Resources r3 = r3.getResources()
            int r2 = r3.getInteger(r2)
            float r3 = (float) r2
            android.content.Context r2 = r0.ctx
            android.content.res.Resources r2 = r2.getResources()
            r4 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r2 = r2.getBoolean(r4)
            if (r2 == 0) goto L4c8
            r14 = 4
            goto L4c9
        L4c8:
            r14 = r8
        L4c9:
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r5.getEntities()
            if (r2 == 0) goto L4d1
            int r11 = r2.length
            goto L4d3
        L4d1:
            r11 = r16
        L4d3:
            int r4 = java.lang.Math.min(r14, r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = r0.getConcertItemsToDisplay(r5)
            r5 = r28
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L4e1:
            r0 = r25
            r5 = r27
            boolean r3 = r1.equals(r15)
            if (r3 != 0) goto L4ed
            goto L595
        L4ed:
            boolean r3 = r0.isAddMusicMode
            if (r3 == 0) goto L4f4
            r12 = r22
            goto L4fe
        L4f4:
            android.content.Context r3 = r0.ctx
            android.content.res.Resources r3 = r3.getResources()
            int r12 = r3.getInteger(r2)
        L4fe:
            float r3 = (float) r12
            r4 = 4
            r2 = r5
            r5 = r28
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L507:
            r0 = r25
            java.lang.String r2 = "radio-shows"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L51f
            goto L595
        L513:
            r0 = r25
            java.lang.String r2 = "featured-albums"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L51f
            goto L595
        L51f:
            android.content.Context r2 = r0.ctx
            android.content.res.Resources r2 = r2.getResources()
            boolean r3 = r0.isAddMusicMode
            if (r3 == 0) goto L52d
            r3 = 2131427448(0x7f0b0078, float:1.8476513E38)
            goto L530
        L52d:
            r3 = 2131427358(0x7f0b001e, float:1.847633E38)
        L530:
            int r2 = r2.getInteger(r3)
            float r3 = (float) r2
            r4 = 1
            r2 = r27
            r5 = r28
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L53e:
            r0 = r25
            boolean r2 = r1.equals(r11)
            if (r2 != 0) goto L547
            goto L595
        L547:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.getCurrentData()
            boolean r2 = r2 instanceof com.apple.android.music.mediaapi.models.RecordLabel
            if (r2 == 0) goto L55e
            android.content.Context r2 = r0.ctx
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131427452(0x7f0b007c, float:1.847652E38)
            int r12 = r2.getInteger(r3)
            r4 = r12
            goto L560
        L55e:
            r4 = r22
        L560:
            if (r13 == 0) goto L579
            if (r7 != 0) goto L579
            android.content.Context r2 = r0.ctx
            android.content.res.Resources r2 = r2.getResources()
            java.lang.ThreadLocal<android.util.TypedValue> r3 = p253m2.g.f65057a
            r3 = 2131165605(0x7f0701a5, float:1.7945432E38)
            float r2 = r2.getFloat(r3)
        L573:
            r5 = r28
            r3 = r2
            r2 = r27
            goto L589
        L579:
            android.content.Context r2 = r0.ctx
            android.content.res.Resources r2 = r2.getResources()
            java.lang.ThreadLocal<android.util.TypedValue> r3 = p253m2.g.f65057a
            r3 = 2131165642(0x7f0701ca, float:1.7945507E38)
            float r2 = r2.getFloat(r3)
            goto L573
        L589:
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L58d:
            r0 = r25
            boolean r2 = r1.equals(r10)
            if (r2 != 0) goto L5a4
        L595:
            r27.getTitle()
            int r2 = r0.standardSwooshItemCountOnScreen
            float r3 = (float) r2
            r4 = 1
            r2 = r27
            r5 = r28
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L5a4:
            int r1 = r0.standardSwooshItemCountOnScreen
            float r3 = (float) r1
            r4 = 2
            r1 = r26
            r2 = r27
            r5 = r28
            r0.addAbsolutePeekCarousel(r1, r2, r3, r4, r5)
            return
        L5b2:
            r1 = r3
            boolean r0 = r1.equals(r9)
            if (r0 == 0) goto L5bc
            r25.addAboutSection()
        L5bc:
            return
    }

    public final void setAddMusicMode(boolean r2) {
            r1 = this;
            r1.isAddMusicMode = r2
            android.content.Context r0 = r1.ctx
            android.content.res.Resources r0 = r0.getResources()
            if (r2 == 0) goto Le
            r2 = 2131427448(0x7f0b0078, float:1.8476513E38)
            goto L11
        Le:
            r2 = 2131427359(0x7f0b001f, float:1.8476332E38)
        L11:
            int r2 = r0.getInteger(r2)
            r1.standardSwooshItemCountOnScreen = r2
            return
    }

    public final void setCurrentData(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.currentData = r2
            return
    }

    public final void setEditSession(J9.a r1) {
            r0 = this;
            r0.editSession = r1
            return
    }

    public final void setFirstConcertShelfEpoxyIndex(int r1) {
            r0 = this;
            r0.firstConcertShelfEpoxyIndex = r1
            return
    }

    public final void setImpressionLogger(N8.d r1) {
            r0 = this;
            r0.impressionLogger = r1
            return
    }

    public final void setNumOfFragmentsToPop(int r1) {
            r0 = this;
            r0.numOfFragmentsToPop = r1
            return
    }

    public final void setRecommendationId(java.lang.String r1) {
            r0 = this;
            r0.recommendationId = r1
            return
    }

    public final void setSelectedItemIds(java.util.Set<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.selectedItemIds = r2
            return
    }
}
